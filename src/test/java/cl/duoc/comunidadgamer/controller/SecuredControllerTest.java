package cl.duoc.comunidadgamer.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SecuredControllerTest {

    private SecuredController controller;

    @BeforeEach
    void setUp() {

        controller =
                new SecuredController();
    }

    @Test
    void secureDebeRetornarMensajePersonalizado() {

        String resultado =
                controller.secure(
                        "Nacho");

        assertEquals(
                "Bienvenido Nacho, acceso autorizado mediante JWT.",
                resultado);
    }

    @Test
    void secureDebeAceptarInvitado() {

        String resultado =
                controller.secure(
                        "Invitado");

        assertEquals(
                "Bienvenido Invitado, acceso autorizado mediante JWT.",
                resultado);
    }
}