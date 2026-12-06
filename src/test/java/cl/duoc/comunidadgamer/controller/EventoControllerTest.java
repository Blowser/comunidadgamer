package cl.duoc.comunidadgamer.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import cl.duoc.comunidadgamer.entity.Evento;

@SpringBootTest
class EventoControllerTest {

    @Autowired
    private EventoController controller;



    @Test
    void controllerDebeCrearse() {

        assertThat(controller)
                .isNotNull();
    }

    @Test
    void crearEventoDebeRetornarVista() {

        String vista =
                controller.crearEvento();

        assertEquals(
                "crear-evento",
                vista);
    }

    @Test
    void guardarEventoDebeRedireccionar() {

        Evento evento =
                new Evento(
                        null,
                        "Torneo Pokémon",
                        "TCG",
                        "Valparaíso",
                        "Presencial");

        String vista =
                controller.guardarEvento(
                        evento);

        assertEquals(
                "redirect:/eventos",
                vista);
    }

    @Test
    void eventosDebeRetornarVistaEventos() {

        Model model =
                new ConcurrentModel();

        String vista =
                controller.eventos(
                        model);

        assertEquals(
                "eventos",
                vista);
    }
}