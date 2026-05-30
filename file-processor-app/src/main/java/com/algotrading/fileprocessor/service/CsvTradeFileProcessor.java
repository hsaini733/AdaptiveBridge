package com.algotrading.fileprocessor.service;

import com.algotrading.fileprocessor.config.FileProcessorProperties;
import com.algotrading.common.model.Decision;
import com.algotrading.common.model.TradeRequest;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Service
public class CsvTradeFileProcessor {

    public List<TradeRequest> parseFile(FileProcessorProperties properties) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(properties.getInputFile()));
        if (lines.size() < 2) {
            throw new IllegalArgumentException("Input file must include decision and at least one symbol row");
        }

        String decisionLine = lines.get(0).trim();
        if (!decisionLine.toLowerCase().startsWith("decision:")) {
            throw new IllegalArgumentException("First line must be in format: decision: Buy|Sell|Hold");
        }

        Decision decision = Decision.fromInput(decisionLine.split(":", 2)[1]);
        List<TradeRequest> requests = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isBlank()) {
                continue;
            }

            String[] parts = line.split(",");
            if (parts.length != 3) {
                throw new IllegalArgumentException("Invalid row at line " + (i + 1) + ": " + line);
            }

            TradeRequest request = new TradeRequest();
            request.setSymbol(parts[0].trim().toUpperCase());
            request.setBid(Double.parseDouble(parts[1].trim()));
            request.setAsk(Double.parseDouble(parts[2].trim()));
            request.setDecision(decision);
            request.setQuantity(1);
            request.setPriceOffset(properties.getPriceOffset());
            requests.add(request);
        }
        return requests;
    }
}
