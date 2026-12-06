package cl.duoc.comunidadgamer.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cl.duoc.comunidadgamer.entity.Perfil;

class PerfilServiceTest {

    private PerfilService perfilService;

    @BeforeEach
    void setUp() {
        perfilService = new PerfilService();
    }

    @Test
    void obtenerPerfilExistente() {

        Perfil perfil =
                perfilService.obtenerPerfil("admin");

        assertNotNull(perfil);
        assertEquals(
                "MegaManectric",
                perfil.getNickname());
    }

    @Test
    void existePerfilDebeRetornarTrue() {

        assertTrue(
                perfilService.existePerfil(
                        "admin"));
    }

    @Test
    void existePerfilDebeRetornarFalse() {

        assertFalse(
                perfilService.existePerfil(
                        "pikachu"));
    }

    @Test
    void actualizarPerfilDebeGuardarCambios() {

        Perfil nuevoPerfil =
                new Perfil(
                        "CharizardMaster",
                        "Guerrero Legendario",
                        "Minecraft");

        perfilService.actualizarPerfil(
                "admin",
                nuevoPerfil);

        Perfil actualizado =
                perfilService.obtenerPerfil(
                        "admin");

        assertEquals(
                "CharizardMaster",
                actualizado.getNickname());

        assertEquals(
                "Minecraft",
                actualizado.getJuegoFavorito());
    }
}