package com.Integrador.Order.controller;

import enums.OrderStatus;

public class ChangeOrderStatusRequest {
    private OrderStatus newStatus;

    public OrderStatus getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(OrderStatus newStatus) {
        this.newStatus = newStatus;
    }
}
