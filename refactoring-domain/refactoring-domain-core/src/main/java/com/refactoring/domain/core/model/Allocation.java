package com.refactoring.domain.core.model;

public class Allocation {
    private int remainingStock;
    private FulfillmentStatus fulfillment;

    public Allocation(int remainingStock, FulfillmentStatus fulfillment) {
        this.remainingStock = remainingStock;
        this.fulfillment = fulfillment;
    }

    public Allocation() {
    }

    public int getRemainingStock() {
        return remainingStock;
    }

    public void setRemainingStock(int remainingStock) {
        this.remainingStock = remainingStock;
    }

    public FulfillmentStatus getFulfillment() {
        return fulfillment;
    }

    public void setFulfillment(FulfillmentStatus fulfillment) {
        this.fulfillment = fulfillment;
    }
}
