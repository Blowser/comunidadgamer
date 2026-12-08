package cl.duoc.comunidadgamer.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class LoginRequestTest {

    @Test
    void gettersYSettersFuncionan() {

        LoginRequest request =
                new LoginRequest();

        request.setUsername(
                "admin");

        request.setPassword(
                "1234");

        assertEquals(
                "admin",
                request.getUsername());

        assertEquals(
                "1234",
                request.getPassword());
    }
}