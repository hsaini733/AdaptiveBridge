package com.algotrading.booking.service;

import com.algotrading.common.model.Decision;
import com.algotrading.common.model.TradeRequest;
import com.algotrading.common.model.TradeResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class BookingEngine {

    public TradeResponse process(TradeRequest request) {
        TradeResponse response = new TradeResponse();
        response.setSymbol(request.getSymbol());
        response.setQuantity(request.getQuantity());
        response.setAction(request.getDecision().name());

        if (request.getDecision() == Decision.HOLD) {
            response.setStatus("SKIPPED");
            response.setBookedPrice(0.0);
            response.setMessage("Decision HOLD: no trade booked.");
            return response;
        }

        double bookedPrice;
        if (request.getDecision() == Decision.BUY) {
            bookedPrice = Math.min(request.getAsk(), request.getBid()) - request.getPriceOffset();
        } else {
            bookedPrice = Math.max(request.getBid(), request.getAsk()) + request.getPriceOffset();
        }

        response.setStatus("BOOKED");
        response.setBookedPrice(round(bookedPrice));
        response.setMessage("Booked " + request.getDecision() + " " + request.getQuantity() + " share(s).");
        return response;
    }

    private double round(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
