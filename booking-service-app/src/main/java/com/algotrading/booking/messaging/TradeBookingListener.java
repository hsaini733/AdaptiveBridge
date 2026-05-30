package com.algotrading.booking.messaging;

import com.algotrading.common.model.TradeRequest;
import com.algotrading.common.model.TradeResponse;
import com.algotrading.booking.service.BookingEngine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class TradeBookingListener {

    private static final Logger log = LoggerFactory.getLogger(TradeBookingListener.class);
    private final BookingEngine bookingEngine;

    public TradeBookingListener(BookingEngine bookingEngine) {
        this.bookingEngine = bookingEngine;
    }

    @RabbitListener(queues = "${app.request-queue}")
    public TradeResponse onTradeRequest(TradeRequest request) {
        log.info("Received symbol={} decision={} bid={} ask={}",
                request.getSymbol(), request.getDecision(), request.getBid(), request.getAsk());
        return bookingEngine.process(request);
    }
}
