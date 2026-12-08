package cl.duoc.comunidadgamer.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class LoginResponseTest {

    @Test
    void constructorDebeAsignarToken() {

        LoginResponse response =
                new LoginResponse(
                        "token-prueba");

        assertEquals(
                "token-prueba",
                response.getToken());
    }

    @Test
    void setterDebeModificarToken() {

        LoginResponse response =
                new LoginResponse();

        response.setToken(
                "nuevo-token");

        assertEquals(
                "nuevo-token",
                response.getToken());
    }
}