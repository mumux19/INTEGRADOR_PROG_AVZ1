package model;

import enums.UserStatus;
import exception.UserException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UserTest {
    @Test
    public void factoryCreatesUserSuccess() {

        User user = User.create(
                "Agustin@gmail.com",
                "123456789B",
                "ACT12345",
                60
        );
        Assertions.assertNotNull(user);


    }
    @Test
    public void factoryThrowsException() {
        Assertions.assertThrows(UserException.class, ()-> User.create(
                null,
                "123456789B",
                "ACT12345",
                60

        ));

        Assertions.assertThrows(UserException.class, ()-> User.create(
                "Agustin@gmail.com",
                "",
                "ACT12345",
                60

        ));

        Assertions.assertThrows(UserException.class, ()-> User.create(
                "Agustin@gmail.com",
                "123456789B",
                null,
                60
        ));



    }
    //Test activate

    @Test
    public void testActivate_happy() {
        // Arrange
        User user = User.create("juan@test.com", "pass", "1234", 30);

        // Act
        user.activate("1234");

        // Assert
        Assertions.assertEquals(UserStatus.ACTIVE, user.getStatus());

    }

    @Test
    public void testActivate_ThorowException_InvalidCode() {
        // Arrange
        User user = User.create("Agustin@gmail.com", "1234AB", "CODE123", 30);

        // Act
        UserException Exception=Assertions.assertThrows(UserException.class, () -> {
            user.activate("1234B"); //el codigo es incorrecto
        });

        // Assert
        Assertions.assertEquals("Código de activación incorrecto", Exception.getMessage());

    }

    @Test
    public void testActivate_ThorowException_ExpiredCode() {
        // Arrange
        User user = User.create("Agustin@gmail.com", "1234AB", "CODE123", -10); // Expirado

        // Act
        UserException Exception = Assertions.assertThrows(UserException.class, () -> {
            user.activate("CODE123"); //el codigo es correcto pero expirado
        });
        // Assert
        Assertions.assertEquals("El código de activación ha expirado", Exception.getMessage());

        //cambiamos es estado a expirado
        Assertions.assertEquals(UserStatus.EXPIRED, user.getStatus());

    }

    @Test
    public void testActivate_ThorowException_AlreadyActive() {
        // Arrange
        User user = User.create("agustin@gmail.com", "1234AB", "CODE123", 30);
        user.activate("CODE123"); // Activo el usuario

        // Act
        UserException Exception = Assertions.assertThrows(UserException.class, () -> {
            user.activate("12345AB"); // Intento activar nuevamente
        });

        Assertions.assertEquals("El usuario ya está activo", Exception.getMessage());

    }

    public void testActivate_ThorowException_AlreadyExpired() {
        // Arrange
        User user = User.create("agustin@gmail.com", "1234AB", "CODE123", 30); // Usuario expirado manualmente
        user.expire();

        // Act
        UserException Exception = Assertions.assertThrows(UserException.class, () -> {
            user.activate("1234AB"); // Intento activar un usuario expirado
        });
        Assertions.assertEquals("El usuario está expirado y no se puede activar", Exception.getMessage());


    }


    //test expire
    @Test
    public void testExpire_ChangeStatusToExpired_whenPending() {
        // Arrange
        User user = User.create("Agustin@gmail.com", "1234AB", "CODE123", 30); // Usuario en estado PENDING
        // Act
        user.expire();
        // Assert
        Assertions.assertEquals(UserStatus.EXPIRED, user.getStatus());

    }

    @Test
    public void testExpire_NoStatusChange_whenActive() {
        User user = User.create("juan@test.com", "12345ABC", "1234", 30);
        user.activate("1234"); // Primero lo activamos
        Assertions.assertEquals(UserStatus.ACTIVE, user.getStatus());

        // Act
        user.expire(); // Intentamos expirarlo

        //un usuario activo no expira así
        Assertions.assertEquals(UserStatus.ACTIVE, user.getStatus());

    }


}
