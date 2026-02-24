package com.Integrador.Order.persistence;

import com.Integrador.Order.crud.OrderCrud;
import com.Integrador.Order.entity.OrderData;
import com.Integrador.Order.mapper.OrderMapper;
import exception.OrderException;
import jdk.jfr.Percentage;
import model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import output.OrderOutPut;

import java.util.Optional;


@Repository
public class OrderRepository implements OrderOutPut {

    private final OrderCrud orderCrud;


    public OrderRepository(OrderCrud orderCrud) {
        this.orderCrud = orderCrud;
    }

    @Override
    public Boolean save(Order order) {
        if(order==null){
            throw new OrderException("Order no puede ser null");

        }

        OrderData orderData= OrderMapper.orderMapperCoreAData(order);
        orderCrud.save(orderData);
        return true;

    }

    @Override
    public Order findById(Long id) {
        if(id==null){
            throw new OrderException("Order no encontrada");

        }
        Optional<OrderData> orderDataOptional=orderCrud.findById(id);


        return orderDataOptional.map(OrderMapper::orderMapperDataCore).orElse(null);
    }

}