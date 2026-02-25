package model;

import enums.OrderStatus;
import enums.UserStatus;
import exception.ChangeOrderException;
import exception.OrderException;
import jdk.jshell.Snippet;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Order {
    private Long id;
    private User user;
    private OrderStatus status;
    private BigDecimal amount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Order(User user, BigDecimal amount) {
        this.user = user;
        this.amount = amount;
        this.status = OrderStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Order(Long id, User user, OrderStatus status, BigDecimal amount, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.user = user;
        this.status = status;
        this.amount = amount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Order() {
    }


    // FACTORY METHOD
    public static Order create(User user, BigDecimal amount) {
       if(user==null){
              throw new OrderException("el usuario no puede ser nulo");
       }

        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new OrderException("Solo usuarios activos pueden crear órdenes");
        }
        if (amount == null) {
            throw new OrderException("El monto no puede ser nulo");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new OrderException("El monto debe ser mayor a 0");
        }


        return new Order(user, amount);
    }

    // Lógica de transición de estados
    public void process() {
        if (this.status != OrderStatus.PENDING) {
            throw new OrderException("Solo órdenes pendientes pueden ser procesadas");
        }
        this.status = OrderStatus.PROCESSING;
        this.updatedAt = LocalDateTime.now();
    }

    public void approve() {
        if (this.status != OrderStatus.PROCESSING) {
            throw new OrderException("La orden debe estar en proceso para ser aprobada");
        }
        this.status = OrderStatus.APPROVED;
        this.updatedAt = LocalDateTime.now();
    }

    public void reject() {
        if (this.status != OrderStatus.PROCESSING) {
            throw new OrderException("La orden debe estar en proceso para ser rechazada");
        }
        this.status = OrderStatus.REJECTED;
        this.updatedAt = LocalDateTime.now();
    }

    public void cancel() {
        if (this.status != OrderStatus.PENDING) {
            throw new OrderException("Solo se pueden cancelar órdenes pendientes");
        }
        this.status = OrderStatus.CANCELLED;
        this.updatedAt = LocalDateTime.now();
    }

    // Getters
    public User getUser() { return user; }
    public OrderStatus getStatus() { return status; }
    public BigDecimal getAmount() { return amount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }


    public void changeStatus(OrderStatus newStatus) {
        if(this.status==newStatus) return;

         boolean isValidTransition = switch (this.status) {
            case PENDING -> (newStatus == OrderStatus.PROCESSING || newStatus == OrderStatus.CANCELLED);
            case PROCESSING -> (newStatus == OrderStatus.APPROVED || newStatus == OrderStatus.REJECTED);
            default -> false; // APPROVED, REJECTED, CANCELLED son estados finales
        };

        if (!isValidTransition) {
            throw new ChangeOrderException("Transición inválida: No se puede cambiar de " + this.status + " a " + newStatus);
        }

        this.status = newStatus;
    }

    public static Order restore(Long id, User user, OrderStatus status, BigDecimal amount, LocalDateTime createdAt, LocalDateTime updatedAt) {
        Order order = new Order(user, amount);

        order.id = id;
        order.status = status;
        order.createdAt = createdAt;
        order.updatedAt = updatedAt;

        return order;
    }

    public Long getId() {
        return id;
    }

    public void setUser(User user) {
        this.user = user;
    }
}