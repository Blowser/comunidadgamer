package cl.duoc.comunidadgamer.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cl.duoc.comunidadgamer.entity.Evento;

class EventoServiceTest {

    private EventoService eventoService;

    @BeforeEach
    void setUp() {
        eventoService = new EventoService();
    }

    @Test
    void agregarEventoDebeAsignarId() {

        Evento evento =
                new Evento(
                        null,
                        "Torneo Pokémon",
                        "TCG",
                        "Valparaíso",
                        "Presencial");

        eventoService.agregarEvento(evento);

        assertNotNull(evento.getId());
        assertEquals(1L, evento.getId());
    }

    @Test
    void obtenerEventoPorIdDebeRetornarEvento() {

        Evento evento =
                new Evento(
                        null,
                        "Torneo Pokémon",
                        "TCG",
                        "Valparaíso",
                        "Presencial");

        eventoService.agregarEvento(evento);

        Evento encontrado =
                eventoService.getEventoById(
                        evento.getId());

        assertNotNull(encontrado);
        assertEquals(
                "Torneo Pokémon",
                encontrado.getNombre());
    }

    @Test
    void actualizarEventoDebeModificarDatos() {

        Evento evento =
                new Evento(
                        null,
                        "Evento Original",
                        "TCG",
                        "Valparaíso",
                        "Presencial");

        eventoService.agregarEvento(evento);

        Evento actualizado =
                new Evento();

        actualizado.setNombre(
                "Evento Nuevo");
        actualizado.setCategoria(
                "Minecraft");
        actualizado.setUbicacion(
                "Online");
        actualizado.setModalidad(
                "Online");

        actualizado.setDescripcion(
                "Nueva descripción");

        actualizado.setFecha(
                "2026-12-31");

        actualizado.setOrganizador(
                "Nacho");

        eventoService.actualizarEvento(
                evento.getId(),
                actualizado);

        Evento resultado =
                eventoService.getEventoById(
                        evento.getId());

        assertEquals(
                "Evento Nuevo",
                resultado.getNombre());

        assertEquals(
                "Minecraft",
                resultado.getCategoria());
    }

    @Test
    void eliminarEventoDebeRemoverEvento() {

        Evento evento =
                new Evento(
                        null,
                        "Evento Temporal",
                        "TCG",
                        "Valparaíso",
                        "Presencial");

        eventoService.agregarEvento(evento);

        eventoService.eliminarEvento(
                evento.getId());

        Evento resultado =
                eventoService.getEventoById(
                        evento.getId());

        assertNull(resultado);
    }
}