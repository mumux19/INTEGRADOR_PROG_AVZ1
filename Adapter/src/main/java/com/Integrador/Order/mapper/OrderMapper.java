package com.Integrador.Order.mapper;

import com.Integrador.Order.entity.OrderData;
import com.Integrador.User.entity.UserData;
import com.Integrador.User.mapper.UserMapper;
import model.Order;
import model.User;

public class OrderMapper {

    //de data a core
    public static Order orderMapperDataCore(OrderData data) {

        if(data==null) return null;
        User userCore = UserMapper.userMapperDataCore(data.getUser());

        //utilizo el constructor que cree publico para mantener el estado real y su fechas originales
        //porque si utilizo el metodo create, se asignan el estado pending y la fecha actual
        // y se borra el estado real
        return new Order(
                data.getId(),
                userCore,
                data.getStatus(),
                data.getAmount(),
                data.getCreatedAt(),
                data.getUpdatedAt()
        );
    }

    //de core a data
    public static OrderData orderMapperCoreAData(Order order) {
        if(order==null) return null;
        return OrderData.createOrderData(order);
    }
}
