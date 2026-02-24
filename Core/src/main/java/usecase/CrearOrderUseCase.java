package usecase;

import exception.OrderUseCaseException;
import exception.UserException;
import exception.UserUseCaseException;
import input.CreateOrderInput;
import model.Order;
import model.User;
import output.OrderOutPut;
import output.UserOutPut;

import java.math.BigDecimal;

public class CrearOrderUseCase implements CreateOrderInput {

    private final OrderOutPut orderOutPut;
    private final UserOutPut userOutPut;

    public CrearOrderUseCase(OrderOutPut orderOutPut, UserOutPut userOutPut) {
        this.orderOutPut = orderOutPut;
        this.userOutPut = userOutPut;
    }


    @Override
    public Order createOrder(Long userId, BigDecimal amount) {
       //Buscamos el usuario usado el UserOutPut
        User user= userOutPut.findById(userId);
        if(user==null){
            throw new UserUseCaseException("Usuario no encontrado");
        }
        //Creamos la orden usando el factory
        Order order= Order.create(user, amount);
        //Guardamos la orden usando el OrderOutPut
        if(!orderOutPut.save(order)){
            throw new OrderUseCaseException("Error al guardar la orden");
        }
        return order;
    }


}
