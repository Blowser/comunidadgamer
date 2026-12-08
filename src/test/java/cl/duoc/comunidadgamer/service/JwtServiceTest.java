package cl.duoc.comunidadgamer.service;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Field;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JwtServiceTest {

    private JwtService jwtService;

    @BeforeEach
    void setUp() throws Exception {

        jwtService = new JwtService();

        Field secretField =
                JwtService.class.getDeclaredField("secret");

        secretField.setAccessible(true);

        secretField.set(
                jwtService,
                "ComunidadGamerSuperSecretKeyParaJWT2026");
    }

    @Test
    void generateTokenDebeCrearToken() {

        String token =
                jwtService.generateToken(
                        "admin",
                        List.of("ROLE_ADMIN"));

        assertNotNull(token);
        assertFalse(token.isEmpty());
    }

    @Test
    void extractUsernameDebeRetornarUsuario() {

        String token =
                jwtService.generateToken(
                        "admin",
                        List.of("ROLE_ADMIN"));

        String username =
                jwtService.extractUsername(token);

        assertEquals(
                "admin",
                username);
    }

    @Test
    void validateTokenDebeRetornarTrue() {

        String token =
                jwtService.generateToken(
                        "admin",
                        List.of("ROLE_ADMIN"));

        assertTrue(
                jwtService.validateToken(token));
    }

    @Test
    void validateTokenDebeRetornarFalse() {

        assertFalse(
                jwtService.validateToken(
                        "token-falso"));
    }
}