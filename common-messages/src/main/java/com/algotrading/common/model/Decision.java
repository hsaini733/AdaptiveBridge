package com.algotrading.common.model;

public enum Decision {
    BUY,
    SELL,
    HOLD;

    public static Decision fromInput(String raw) {
        return Decision.valueOf(raw.trim().toUpperCase());
    }
}
