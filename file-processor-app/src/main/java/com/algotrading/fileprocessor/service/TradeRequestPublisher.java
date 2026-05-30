package com.algotrading.fileprocessor.service;

import com.algotrading.fileprocessor.config.FileProcessorProperties;
import com.algotrading.common.model.TradeRequest;
import com.algotrading.common.model.TradeResponse;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class TradeRequestPublisher {

    private final RabbitTemplate rabbitTemplate;
    private final FileProcessorProperties properties;

    public TradeRequestPublisher(RabbitTemplate rabbitTemplate, FileProcessorProperties properties) {
        this.rabbitTemplate = rabbitTemplate;
        this.properties = properties;
    }

    public TradeResponse publish(TradeRequest request) {
        Object response = rabbitTemplate.convertSendAndReceive("", properties.getRequestQueue(), request);
        if (response instanceof TradeResponse tradeResponse) {
            return tradeResponse;
        }
        throw new IllegalStateException("Unexpected response from booking service for symbol: " + request.getSymbol());
    }
}
