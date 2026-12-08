package cl.duoc.comunidadgamer.controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

class HomeControllerTest {

    private HomeController controller;

    @BeforeEach
    void setUp() {

        controller =
                new HomeController();
    }

    @Test
    void homeDebeRetornarVistaHome() {

        Model model =
                new ConcurrentModel();

        String vista =
                controller.home(
                        "Nacho",
                        model);

        assertEquals(
                "Home",
                vista);
    }

    @Test
    void homeDebeAgregarNombreAlModelo() {

        Model model =
                new ConcurrentModel();

        controller.home(
                "Nacho",
                model);

        assertEquals(
                "Nacho",
                model.getAttribute(
                        "name"));
    }

    @Test
    void rootDebeRetornarVistaHome() {

        Model model =
                new ConcurrentModel();

        String vista =
                controller.root(
                        "Comunidad Gamer",
                        model);

        assertEquals(
                "Home",
                vista);
    }

    @Test
    void rootDebeAgregarNombreAlModelo() {

        Model model =
                new ConcurrentModel();

        controller.root(
                "Comunidad Gamer",
                model);

        assertEquals(
                "Comunidad Gamer",
                model.getAttribute(
                        "name"));
    }

    @Test
    void loginDebeRetornarVistaLogin() {

        String vista =
                controller.login();

        assertEquals(
                "login",
                vista);
    }
}