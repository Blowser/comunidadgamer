package cl.duoc.comunidadgamer.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

import cl.duoc.comunidadgamer.entity.LoginRequest;
import cl.duoc.comunidadgamer.entity.LoginResponse;
import cl.duoc.comunidadgamer.service.JwtService;

class AuthControllerTest {

    private JwtService jwtService;
    private UserDetailsService userDetailsService;
    private PasswordEncoder passwordEncoder;

    private AuthController controller;

    @BeforeEach
    void setUp() {

        jwtService = mock(JwtService.class);
        userDetailsService = mock(UserDetailsService.class);
        passwordEncoder = mock(PasswordEncoder.class);

        controller = new AuthController(
                jwtService,
                userDetailsService,
                passwordEncoder);
    }

    @Test
    void loginDebeRetornarToken() {

        LoginRequest request =
                new LoginRequest();

        request.setUsername("admin");
        request.setPassword("1234");

        UserDetails user =
                new User(
                        "admin",
                        "password-encriptada",
                        List.of(
                                new SimpleGrantedAuthority(
                                        "ROLE_ADMIN")));

        when(userDetailsService.loadUserByUsername("admin"))
                .thenReturn(user);

        when(passwordEncoder.matches(
                "1234",
                "password-encriptada"))
                        .thenReturn(true);

        when(jwtService.generateToken(
                anyString(),
                anyList()))
                        .thenReturn("token-prueba");

        LoginResponse response =
                controller.login(request);

        assertEquals(
                "token-prueba",
                response.getToken());
    }

    @Test
    void loginDebeLanzarExcepcionCuandoPasswordEsIncorrecta() {

        LoginRequest request =
                new LoginRequest();

        request.setUsername("admin");
        request.setPassword("incorrecta");

        UserDetails user =
                new User(
                        "admin",
                        "password-encriptada",
                        List.of());

        when(userDetailsService.loadUserByUsername("admin"))
                .thenReturn(user);

        when(passwordEncoder.matches(
                "incorrecta",
                "password-encriptada"))
                        .thenReturn(false);

        assertThrows(
                RuntimeException.class,
                () -> controller.login(request));
    }
}