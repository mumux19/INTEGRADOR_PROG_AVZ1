package com.Integrador.Order.entity;

import com.Integrador.User.entity.UserData;
import enums.OrderStatus;
import jakarta.persistence.*;
import model.Order;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="orders")

public class OrderData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //hago relacion mucho a uno

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private UserData user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public OrderData() {}

    //Contructor
    public OrderData(Long id, UserData user, OrderStatus status, BigDecimal amount,
                     LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.user = user;
        this.status = status;
        this.amount = amount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    //Factory
    public static OrderData createOrderData(Order order) {
        // Necesitamos convertir el User de dominio a UserData
        UserData userData = UserData.createUserData(order.getUser());

        return new OrderData(
                order.getId(),
                userData,
                order.getStatus(),
                order.getAmount(),
                order.getCreatedAt(),
                order.getUpdatedAt()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public UserData getUser() {
        return user;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }



}
