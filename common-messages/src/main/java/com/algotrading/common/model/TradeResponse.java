package com.algotrading.common.model;

public class TradeResponse {
    private String symbol;
    private String status;
    private String action;
    private int quantity;
    private double bookedPrice;
    private String message;

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getBookedPrice() {
        return bookedPrice;
    }

    public void setBookedPrice(double bookedPrice) {
        this.bookedPrice = bookedPrice;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
