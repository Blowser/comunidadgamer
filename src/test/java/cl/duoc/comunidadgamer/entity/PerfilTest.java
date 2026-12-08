package cl.duoc.comunidadgamer.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PerfilTest {

    @Test
    void constructorDebeAsignarValores() {

        Perfil perfil =
                new Perfil(
                        "PikachuMaster",
                        "Entrenador",
                        "Pokemon TCG");

        assertEquals(
                "PikachuMaster",
                perfil.getNickname());

        assertEquals(
                "Entrenador",
                perfil.getAvatar());

        assertEquals(
                "Pokemon TCG",
                perfil.getJuegoFavorito());
    }

    @Test
    void gettersYSettersDebenFuncionar() {

        Perfil perfil =
                new Perfil();

        perfil.setNickname("Nacho");
        perfil.setAvatar("Arquero");
        perfil.setJuegoFavorito("Minecraft");

        assertEquals(
                "Nacho",
                perfil.getNickname());

        assertEquals(
                "Arquero",
                perfil.getAvatar());

        assertEquals(
                "Minecraft",
                perfil.getJuegoFavorito());
    }
}