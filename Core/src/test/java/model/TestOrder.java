package model;

import enums.OrderStatus;
import exception.OrderException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestOrder {

    //crea usuario activo para los tests
    private User createActiveUser() {
        User user = User.create("Agustin@gmail.com", "pass", "1234", 30);
        user.activate("1234");
        return user;
    }


    @Test
    void testCreateOrder_HappyPath() {

        User activeUser = createActiveUser();
        BigDecimal amount = new BigDecimal("100.50");


        Order order = Order.create(activeUser, amount);


        assertNotNull(order);
        assertEquals(OrderStatus.PENDING, order.getStatus()); // Debe empezar en PENDING
        assertEquals(amount, order.getAmount());
        assertEquals(activeUser, order.getUser());
        assertNotNull(order.getCreatedAt());
        assertNotNull(order.getUpdatedAt());
    }

    @Test
    public void testCreateOrder_Failed() {
        // Arrange
        User activeUser = createActiveUser();
        BigDecimal amount = new BigDecimal("150.75");
        // Act
        Assertions.assertThrows(OrderException.class, () -> Order.create(null, amount));


        Assertions.assertThrows(OrderException.class, () -> Order.create(activeUser, null));


        Assertions.assertThrows(OrderException.class, () -> Order.create(activeUser, new BigDecimal("-50")));
    }


    @Test
    void testCreateOrder_ThrowsException_UserPending() {
        // Arrange: Usuario PENDING (recién creado entonces sigue estando pendiente)
        User pendingUser = User.create("agustin@gmail.com", "pass", "123", 30);
        BigDecimal amount = BigDecimal.TEN;

        // Act & Assert
        OrderException exception = Assertions.assertThrows(OrderException.class, () -> {
            Order.create(pendingUser, amount);
        });
        assertEquals("Solo usuarios activos pueden crear órdenes", exception.getMessage());
    }

    @Test
    void testCreateOrder_ThrowsException_AmountIsZeroOrNegative() {
        // Arrange
        User activeUser = createActiveUser();

        // Case: Cero
        assertThrows(OrderException.class, () -> Order.create(activeUser, BigDecimal.ZERO));

        // Case: Negativo
        assertThrows(OrderException.class, () -> Order.create(activeUser, new BigDecimal("-10")));
    }


//TEST DE TRANSICIONES

    // PENDING -> PROCESSING
    @Test
    void testProcess_sucess() {
        // Arrange
        Order order = Order.create(createActiveUser(), BigDecimal.TEN);
        assertEquals(OrderStatus.PENDING, order.getStatus()); // Verificamos que la orden empieza en PENDING

        // Act
        order.process();// lo paso a PROCESSING

        // Assert
        assertEquals(OrderStatus.PROCESSING, order.getStatus());// Verificamos que el estado cambió a PROCESSING

        // Verificamos que se actualizó la fecha de modificación
        assertTrue(order.getUpdatedAt().isAfter(order.getCreatedAt()) || order.getUpdatedAt().isEqual(order.getCreatedAt())); //lo que hace es preguntar si la fecha de actualizacion es despues o igual a la de creacion
    }

    @Test
    void testProcess_ThrowsException_StatusCancel() {
        // Arrange: Orden ya cancelada
        Order order = Order.create(createActiveUser(), BigDecimal.TEN);
        order.cancel(); // Ahora está cancelada

        // Act & Assert
        OrderException exception = assertThrows(OrderException.class, () -> {
            order.process();
        });
        assertEquals("Solo órdenes pendientes pueden ser procesadas", exception.getMessage());
    }

    // 2. APPROVE (PROCESSING -> APPROVED)
    @Test
    void testApprove_Sucess() {
        // Arrange
        Order order = Order.create(createActiveUser(), BigDecimal.TEN);
        order.process(); // Paso previo obligatorio

        // Act
        order.approve();

        // Assert
        assertEquals(OrderStatus.APPROVED, order.getStatus());
    }

    @Test
    void testApprove_ThrowsException_WhenStatusIsNotProcessing() {
        // Arrange: Orden recién creada (PENDING), nos saltamos el process()
        Order order = Order.create(createActiveUser(), BigDecimal.TEN);

        // Act & Assert
        OrderException exception = assertThrows(OrderException.class, () -> {
            order.approve();
        });
        assertEquals("La orden debe estar en proceso para ser aprobada", exception.getMessage());
    }

    // 3. REJECT (PROCESSING -> REJECTED)
    @Test
    void testReject_Sucess() {
        // Arrange
        Order order = Order.create(createActiveUser(), BigDecimal.TEN);
        order.process(); // Paso previo obligatorio

        // Act
        order.reject();

        // Assert
        assertEquals(OrderStatus.REJECTED, order.getStatus());
    }

    @Test
    void testReject_ThrowsException_WhenStatusIsNotProcessing() {
        // Arrange: Orden PENDING
        Order order = Order.create(createActiveUser(), BigDecimal.TEN);

        // Act & Assert
        OrderException exception = assertThrows(OrderException.class, () -> {
            order.reject();
        });
        assertEquals("La orden debe estar en proceso para ser rechazada", exception.getMessage());
    }

    // 4. CANCEL (PENDING -> CANCELLED)
    @Test
    void testCancel_Sucess() {
        // Arrange
        Order order = Order.create(createActiveUser(), BigDecimal.TEN);

        // Act
        order.cancel();

        // Assert
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }

    @Test
    void testCancel_ThrowsException_WhenStatusIsNotPending() {
        // Arrange: Orden que ya avanzó a PROCESSING
        Order order = Order.create(createActiveUser(), BigDecimal.TEN);
        order.process();

        // Act & Assert
        OrderException exception = assertThrows(OrderException.class, () -> {
            order.cancel(); // Ya es tarde para cancelar (según tus reglas)
        });
        assertEquals("Solo se pueden cancelar órdenes pendientes", exception.getMessage());
    }
}


