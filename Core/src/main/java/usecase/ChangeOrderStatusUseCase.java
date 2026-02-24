package usecase;

import enums.OrderStatus;
import exception.ChangeOrderException;
import input.ChangeOrderStatusInput;
import model.Order;
import output.OrderOutPut;

public class ChangeOrderStatusUseCase implements ChangeOrderStatusInput {
    private final OrderOutPut orderOutPut;

    public ChangeOrderStatusUseCase(OrderOutPut orderOutPut) {
        this.orderOutPut = orderOutPut;
    }


    @Override
    public Order changeStatus(Long orderId, OrderStatus newStatus) {

        //buscamos la orden por su id
        Order order = orderOutPut.findById(orderId);
        if (order==null){
            throw new ChangeOrderException("Orden no encontrada");
        }
        //cambiamos el estado de la orden usando el metodo nuevo
        order.changeStatus(newStatus);


        if(!orderOutPut.save(order)){
            throw new ChangeOrderException("Error al guardar la orden");
        }

        return order;
    }



}
