package com.Integrador.Order.controller;

import java.math.BigDecimal;

public class CreateOrderRequest {
    private BigDecimal amount;

    public CreateOrderRequest() {
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }


}
