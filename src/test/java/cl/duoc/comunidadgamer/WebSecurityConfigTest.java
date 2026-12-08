package cl.duoc.comunidadgamer;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

import cl.duoc.comunidadgamer.security.JwtAuthorizationFilter;
import cl.duoc.comunidadgamer.security.LoginSuccessHandler;

class WebSecurityConfigTest {

    private WebSecurityConfig config;

    @BeforeEach
    void setUp() {

        JwtAuthorizationFilter jwtFilter =
                mock(JwtAuthorizationFilter.class);

        LoginSuccessHandler loginHandler =
                mock(LoginSuccessHandler.class);

        config =
                new WebSecurityConfig(
                        jwtFilter,
                        loginHandler);
    }

    @Test
    void passwordEncoderDebeCodificarPassword() {

        PasswordEncoder encoder =
                config.passwordEncoder();

        String password =
                "1234";

        String encoded =
                encoder.encode(password);

        assertTrue(
                encoder.matches(
                        password,
                        encoded));
    }

    @Test
    void usersDebeContenerUser() {

        UserDetailsService users =
                config.users();

        UserDetails user =
                users.loadUserByUsername(
                        "user");

        assertNotNull(user);

        assertEquals(
                "user",
                user.getUsername());
    }

    @Test
    void usersDebeContenerAdmin() {

        UserDetailsService users =
                config.users();

        UserDetails admin =
                users.loadUserByUsername(
                        "admin");

        assertNotNull(admin);

        assertEquals(
                "admin",
                admin.getUsername());
    }

    @Test
    void usersDebeContenerDoctor() {

        UserDetailsService users =
                config.users();

        UserDetails doctor =
                users.loadUserByUsername(
                        "doctor");

        assertNotNull(doctor);

        assertEquals(
                "doctor",
                doctor.getUsername());
    }
}