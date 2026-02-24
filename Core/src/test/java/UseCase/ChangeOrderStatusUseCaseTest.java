package UseCase;

import enums.OrderStatus;
import exception.ChangeOrderException;
import model.Order;
import model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import output.OrderOutPut;
import usecase.ChangeOrderStatusUseCase;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ChangeOrderStatusUseCaseTest {
    @Mock
    OrderOutPut orderOutPut;

    private User createActiveUser() {
        User user = User.create("Agustin@gmail.com", "12345AB", "1234", 30);
        user.activate("1234");
        return user;
    }


    @Test
    public void changeOrderStatusSuccess() {

        Long orderId = 1L;

        Order order = Order.create(createActiveUser(), new BigDecimal("100.50"));
        when(orderOutPut.findById(orderId)).thenReturn(order);
        when(orderOutPut.save(order)).thenReturn(true);

        ChangeOrderStatusUseCase useCase = new ChangeOrderStatusUseCase(orderOutPut);

        //act

        Order resultado = useCase.changeStatus(orderId, OrderStatus.PROCESSING);

        Assertions.assertNotNull(resultado);
        Assertions.assertEquals(OrderStatus.PROCESSING, resultado.getStatus());

        verify(orderOutPut).save(order);
    }
    @Test
    public void changeOrderStatusInvalidTransition(){
        Long orderId = 1L;

        Order order = Order.create(createActiveUser(), new BigDecimal("100.50"));

        when(orderOutPut.findById(orderId)).thenReturn(order);

        ChangeOrderStatusUseCase useCase = new ChangeOrderStatusUseCase(orderOutPut);

        ChangeOrderException exception=Assertions.assertThrows(ChangeOrderException.class,()->
                useCase.changeStatus(orderId, OrderStatus.APPROVED)
        );

        Assertions.assertEquals("Transición inválida: No se puede cambiar de PENDING a APPROVED", exception.getMessage());

        verify(orderOutPut,never()).save(any(Order.class));

    }

    @Test
    public void changeOrderStatusNotFound() {
        Long orderId = 1L;

        Order order = Order.create(createActiveUser(), new BigDecimal("100.50"));

        ChangeOrderStatusUseCase useCase = new ChangeOrderStatusUseCase(orderOutPut);

        // Act & Assert
        ChangeOrderException exception = Assertions.assertThrows(ChangeOrderException.class, () ->
                useCase.changeStatus(orderId, OrderStatus.CANCELLED)
        );
        Assertions.assertEquals("Orden no encontrada", exception.getMessage());

        verify(orderOutPut, never()).save(any(Order.class));
    }

    @Test
    public void changeOrderStatusFailSave() {
        Long orderId = 1L;

        Order order = Order.create(createActiveUser(), new BigDecimal("100.50"));

        when(orderOutPut.findById(orderId)).thenReturn(order);

        // Simulamos que la base de datos falla al guardar
        when(orderOutPut.save(any(Order.class))).thenReturn(false);

        ChangeOrderStatusUseCase useCase = new ChangeOrderStatusUseCase(orderOutPut);

        // Act & Assert
        ChangeOrderException exception = Assertions.assertThrows(ChangeOrderException.class, () ->
                useCase.changeStatus(orderId, OrderStatus.PROCESSING));
        Assertions.assertEquals("Error al guardar la orden", exception.getMessage());

        verify(orderOutPut).save(order);
    }

}
