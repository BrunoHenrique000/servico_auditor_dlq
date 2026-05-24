package com.fag.bruno.arquitetura_software.infrastructure.adapters.in.messaging.dto;

public class OrderItemDTO {
    private int sku;
    private int amount;

    public OrderItemDTO() {
    }

    public int getSku() {
        return sku;
    }

    public void setSku(int sku) {
        this.sku = sku;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}