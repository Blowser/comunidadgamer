package cl.duoc.comunidadgamer.security;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import cl.duoc.comunidadgamer.service.JwtService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

class LoginSuccessHandlerTest {

    private JwtService jwtService;
    private LoginSuccessHandler handler;

    @BeforeEach
    void setUp() {

        jwtService = mock(JwtService.class);

        handler =
                new LoginSuccessHandler(
                        jwtService);
    }

    @Test
    void onAuthenticationSuccessDebeCrearCookieYRedireccionar()
            throws Exception {

        HttpServletRequest request =
                mock(HttpServletRequest.class);

        HttpServletResponse response =
                mock(HttpServletResponse.class);

        Authentication authentication =
                mock(Authentication.class);

        when(authentication.getName())
                .thenReturn("admin");

        doReturn(
                List.of(
                        new SimpleGrantedAuthority(
                                "ROLE_ADMIN")))
                .when(authentication)
                .getAuthorities();

        when(jwtService.generateToken(
                anyString(),
                anyList()))
                        .thenReturn(
                                "token-prueba");

        handler.onAuthenticationSuccess(
                request,
                response,
                authentication);

        verify(response)
                .addCookie(any());

        verify(response)
                .sendRedirect("/home");
    }
}