package UseCase;

import enums.OrderStatus;
import exception.OrderException;
import exception.OrderUseCaseException;
import exception.UserUseCaseException;
import model.Order;
import model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import output.OrderOutPut;
import output.UserOutPut;
import usecase.CrearOrderUseCase;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CreateOrderUseCaseTest {

    @Mock
    OrderOutPut orderOutPut;
    @Mock
    UserOutPut userOutPut;
        @Test
        public void createOrderSuccess() {
            Long userId = 10L;
            BigDecimal amount = new BigDecimal("100.00");

            //creamos un usuario activo
            User user = User.create("Agustin@gmail.com", "1234AB","123",30);
            user.activate("123"); //activo el usuario

            when(userOutPut.findById(userId)).thenReturn(user);
            when(orderOutPut.save(any(Order.class))).thenReturn(true);

            CrearOrderUseCase useCase = new CrearOrderUseCase(orderOutPut, userOutPut);


            //act
            Order resultado = useCase.createOrder(userId, amount);

             //assert
            Assertions.assertNotNull(resultado);
            Assertions.assertEquals(amount, resultado.getAmount());
            Assertions.assertEquals(OrderStatus.PENDING, resultado.getStatus());

        }


        @Test
        public void createOrderUserNotFound() {
            Long userId = 10L;
            BigDecimal amount = new BigDecimal("100.00");

            when(userOutPut.findById(userId)).thenReturn(null);

            CrearOrderUseCase useCase = new CrearOrderUseCase(orderOutPut, userOutPut);

            UserUseCaseException exception= Assertions.assertThrows(UserUseCaseException.class, () -> useCase.createOrder(userId, amount));

            Assertions.assertEquals("Usuario no encontrado", exception.getMessage());
        }

        @Test
        public void createOrderUsuarioNoActivo() {
            Long userId = 10L;
            BigDecimal amount = new BigDecimal("100.00");

            //creamos un usuario inactivo
            User userPending = User.create("Agustin@gmail.com", "1234AB","123",30);
            //no activo el usuario
            userPending.setId(userId);

            //mockeamos el UserOutPut para que devuelva el usuario inactivo
            when(userOutPut.findById(userId)).thenReturn(userPending);

            CrearOrderUseCase useCase = new CrearOrderUseCase(orderOutPut, userOutPut);

            OrderException Exception= Assertions.assertThrows(OrderException.class, () -> useCase.createOrder(userId, amount));

            Assertions.assertEquals("Solo usuarios activos pueden crear órdenes", Exception.getMessage());

            verify(orderOutPut, never()).save(any(Order.class)); //verificamos que no se intente guardar la orden

        }

        @Test
        public void createOrderNegativeAmount() {
            Long userId = 10L;
            BigDecimal amount = new BigDecimal("-50.00");

            //creamos un usuario activo
            User userActive = User.create("Agustin@gmail.com", "1234AB", "123", 30);
            userActive.setId(userId);
            userActive.activate("123"); //activo el usuario

            when(userOutPut.findById(userId)).thenReturn(userActive);

            CrearOrderUseCase useCase= new CrearOrderUseCase(orderOutPut, userOutPut);

            OrderException exception = Assertions.assertThrows(OrderException.class, () ->
                    useCase.createOrder(userId, new BigDecimal("-50.00"))
            );
            Assertions.assertEquals("El monto debe ser mayor a 0", exception.getMessage());

            // Aseguramos que no se guardó nada
            verify(orderOutPut, never()).save(any(Order.class));
        }

    @Test
    public void createOrderSaveFails() {
        // Arrange
        Long userId = 1L;
        User activeUser = User.create("juan@test.com", "pass", "123", 30);
        activeUser.setId(userId);
        activeUser.activate("123");

        when(userOutPut.findById(userId)).thenReturn(activeUser);

        when(orderOutPut.save(any(Order.class))).thenReturn(false);

        CrearOrderUseCase useCase = new CrearOrderUseCase(orderOutPut, userOutPut);

        // Act & Assert
        OrderUseCaseException exception = Assertions.assertThrows(OrderUseCaseException.class, () ->
                useCase.createOrder(userId, new BigDecimal("100"))
        );
        Assertions.assertEquals("Error al guardar la orden", exception.getMessage());
    }
}
