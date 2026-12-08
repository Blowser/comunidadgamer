package cl.duoc.comunidadgamer.security;

import static org.mockito.Mockito.*;

import java.lang.reflect.Field;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

class JwtAuthorizationFilterTest {

    private JwtAuthorizationFilter filter;

    @BeforeEach
    void setUp() throws Exception {

        filter = new JwtAuthorizationFilter();

        // Inyectamos el secreto JWT utilizado por el proyecto
        Field secretField =
                JwtAuthorizationFilter.class
                        .getDeclaredField("secret");

        secretField.setAccessible(true);

        secretField.set(
                filter,
                "ComunidadGamerSuperSecretKeyParaJWT2026");
    }

    @Test
    void debeContinuarCuandoNoExisteAuthorizationHeader()
            throws Exception {

        // Simula request sin cabecera Authorization
        HttpServletRequest request =
                mock(HttpServletRequest.class);

        HttpServletResponse response =
                mock(HttpServletResponse.class);

        FilterChain chain =
                mock(FilterChain.class);

        when(request.getHeader("Authorization"))
                .thenReturn(null);

        // Ejecuta el filtro
        filter.doFilterInternal(
                request,
                response,
                chain);

        // Verifica que el flujo continúa normalmente
        verify(chain)
                .doFilter(
                        request,
                        response);
    }

    @Test
    void debeEntrarAlCatchConTokenInvalido()
            throws Exception {

        // Simula request con JWT inválido
        HttpServletRequest request =
                mock(HttpServletRequest.class);

        HttpServletResponse response =
                mock(HttpServletResponse.class);

        FilterChain chain =
                mock(FilterChain.class);

        when(request.getHeader("Authorization"))
                .thenReturn("Bearer token-falso");

        // Fuerza la ruta del catch
        filter.doFilterInternal(
                request,
                response,
                chain);

        // Verifica que incluso después del error
        // el filtro continúa el flujo
        verify(chain)
                .doFilter(
                        request,
                        response);
    }
}