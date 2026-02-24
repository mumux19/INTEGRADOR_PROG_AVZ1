package com.Integrador.Order.controller;

import com.Integrador.Order.entity.OrderDTO;
import model.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import usecase.ChangeOrderStatusUseCase;
import usecase.CrearOrderUseCase;

@RestController

public class OrderController {

    private final ChangeOrderStatusUseCase changeOrderStatusUseCase;
    private final CrearOrderUseCase createOrderUseCase;

    public OrderController(ChangeOrderStatusUseCase changeOrderStatusUseCase, CrearOrderUseCase createOrderUseCase) {
        this.changeOrderStatusUseCase = changeOrderStatusUseCase;
        this.createOrderUseCase = createOrderUseCase;
    }


    //Endpoint para cambiar el estado de una orden
    @PatchMapping("/orders/{orderId}/status")
    public ResponseEntity<OrderDTO> changeOrderStatus(
            @PathVariable Long orderId,@RequestBody ChangeOrderStatusRequest request){


        Order updateOrder= changeOrderStatusUseCase.changeStatus(orderId,request.getNewStatus());

        OrderDTO responseDTO=mapToDTO(updateOrder);
        return ResponseEntity.ok(responseDTO);
    }


    //Endpoint para crear una orden
    @PostMapping("/users/{userId}/orders")
    public ResponseEntity<OrderDTO> createOrder(@PathVariable Long userId, @RequestBody CreateOrderRequest request){
        Order newOrder=createOrderUseCase.createOrder(userId,request.getAmount());

        OrderDTO responseDTO=mapToDTO(newOrder);
        return ResponseEntity.ok(responseDTO);
    }

    private OrderDTO mapToDTO(Order order) {
        return new OrderDTO(order.getId(),
                order.getUser().getId(),
                order.getStatus(),
                order.getAmount(),
                order.getCreatedAt(),
                order.getUpdatedAt());

    }

}
