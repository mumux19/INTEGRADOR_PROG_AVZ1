package com.integrador.Order;

import com.Integrador.Order.controller.ChangeOrderStatusRequest;
import com.Integrador.Order.controller.CreateOrderRequest;
import com.Integrador.Order.controller.OrderController;
import com.Integrador.Order.entity.OrderDTO;
import enums.OrderStatus;
import input.ChangeOrderStatusInput;
import input.CreateOrderInput;
import model.Order;
import model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import usecase.ChangeOrderStatusUseCase;
import usecase.CrearOrderUseCase;

import java.math.BigDecimal;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class OrderControllerTest {


    @Mock
    private CrearOrderUseCase createOrderUseCase;

    @Mock
    private ChangeOrderStatusUseCase changeOrderStatusUseCase;

    @InjectMocks
    private OrderController orderController;

    @Test
    void shouldCreateOrderSuccessfully() {
        BigDecimal amount = new BigDecimal("100.0");


        //esto simula el JSON que es amount
        CreateOrderRequest request = new CreateOrderRequest();
        request.setAmount(amount);

        //creamos un objeto order falso para que cuando el controlador intente convertir la orden a DTO encuentre un usuario
        Order order = new Order();
        order.setUser(new User());

        when(createOrderUseCase.createOrder(1L, amount)).thenReturn(order);

        //llamamos al controlador y le pasamos el id y el req(que simula el JSON)
        ResponseEntity<OrderDTO> response = orderController.createOrder(1L, request);
        // comprobamos si el response da un ok de status
        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(createOrderUseCase).createOrder(1L, amount);
    }


    //prueba el patch que cambia el estado de una orden
    @Test
    void shouldChangeStatusSuccessfully() {
        //esto simula el cuerpo del JSON que pide un nuevo estado "aprobado"
        ChangeOrderStatusRequest req = new ChangeOrderStatusRequest();
        req.setNewStatus(OrderStatus.APPROVED);

        Order order = new Order();
        order.setUser(new User());

        when(changeOrderStatusUseCase.changeStatus(1L, OrderStatus.APPROVED)).thenReturn(order);

        //llamamos al controlador y le pasamos el id y el req(que simula el JSON)
        ResponseEntity<OrderDTO> res = orderController.changeOrderStatus(1L, req);

        Assertions.assertEquals(HttpStatus.OK, res.getStatusCode());
        verify(changeOrderStatusUseCase).changeStatus(1L, OrderStatus.APPROVED);
    }

}
