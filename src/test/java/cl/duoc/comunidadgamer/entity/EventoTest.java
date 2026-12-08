package cl.duoc.comunidadgamer.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class EventoTest {

    @Test
    void constructorDebeAsignarValores() {

        Evento evento =
                new Evento(
                        1L,
                        "Torneo Pokémon",
                        "TCG",
                        "Valparaíso",
                        "Presencial");

        assertEquals(
                1L,
                evento.getId());

        assertEquals(
                "Torneo Pokémon",
                evento.getNombre());

        assertEquals(
                "TCG",
                evento.getCategoria());

        assertEquals(
                "Valparaíso",
                evento.getUbicacion());

        assertEquals(
                "Presencial",
                evento.getModalidad());
    }

    @Test
    void settersYGettersDebenFuncionar() {

        Evento evento =
                new Evento();

        evento.setId(2L);
        evento.setNombre("Evento Test");
        evento.setCategoria("Gaming");
        evento.setUbicacion("Santiago");
        evento.setModalidad("Online");
        evento.setDescripcion("Descripción");
        evento.setFecha("2026-12-31");
        evento.setOrganizador("Nacho");

        assertEquals(2L, evento.getId());
        assertEquals("Evento Test", evento.getNombre());
        assertEquals("Gaming", evento.getCategoria());
        assertEquals("Santiago", evento.getUbicacion());
        assertEquals("Online", evento.getModalidad());
        assertEquals("Descripción", evento.getDescripcion());
        assertEquals("2026-12-31", evento.getFecha());
        assertEquals("Nacho", evento.getOrganizador());
    }
}