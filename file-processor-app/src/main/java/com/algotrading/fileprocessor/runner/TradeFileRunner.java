package com.algotrading.fileprocessor.runner;

import com.algotrading.fileprocessor.config.FileProcessorProperties;
import com.algotrading.common.model.TradeRequest;
import com.algotrading.common.model.TradeResponse;
import com.algotrading.fileprocessor.service.CsvTradeFileProcessor;
import com.algotrading.fileprocessor.service.TradeRequestPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TradeFileRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(TradeFileRunner.class);

    private final FileProcessorProperties properties;
    private final CsvTradeFileProcessor csvTradeFileProcessor;
    private final TradeRequestPublisher tradeRequestPublisher;

    public TradeFileRunner(FileProcessorProperties properties,
                           CsvTradeFileProcessor csvTradeFileProcessor,
                           TradeRequestPublisher tradeRequestPublisher) {
        this.properties = properties;
        this.csvTradeFileProcessor = csvTradeFileProcessor;
        this.tradeRequestPublisher = tradeRequestPublisher;
    }

    @Override
    public void run(String... args) throws Exception {
        List<TradeRequest> requests = csvTradeFileProcessor.parseFile(properties);
        log.info("Loaded {} trade rows from {}", requests.size(), properties.getInputFile());

        int successCount = 0;
        int failedCount = 0;

        for (TradeRequest request : requests) {
            try {
                TradeResponse response = tradeRequestPublisher.publish(request);
                log.info("Response symbol={} status={} action={} qty={} bookedPrice={} message={}",
                        response.getSymbol(), response.getStatus(), response.getAction(),
                        response.getQuantity(), response.getBookedPrice(), response.getMessage());
                if ("BOOKED".equalsIgnoreCase(response.getStatus()) || "SKIPPED".equalsIgnoreCase(response.getStatus())) {
                    successCount++;
                } else {
                    failedCount++;
                }
            } catch (Exception ex) {
                failedCount++;
                log.error("Failed sending request for symbol={}: {}", request.getSymbol(), ex.getMessage());
            }
        }

        log.info("Processing complete. success={} failure={}", successCount, failedCount);
    }
}
