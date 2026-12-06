package cl.duoc.comunidadgamer.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import cl.duoc.comunidadgamer.entity.Perfil;
import cl.duoc.comunidadgamer.service.PerfilService;

import org.springframework.security.core.Authentication;

@SpringBootTest
class PerfilControllerTest {

    @Autowired
    private PerfilController controller;

    @Autowired
    private PerfilService perfilService;

    @Test
    void controllerDebeCrearse() {

        assertThat(controller)
                .isNotNull();
    }

    @Test
    void guardarPerfilDebeRedireccionar() {

        Authentication auth =
                new Authentication() {

                    @Override
                    public String getName() {
                        return "admin";
                    }

                    @Override
                    public Object getPrincipal() {
                        return null;
                    }

                    @Override
                    public Object getDetails() {
                        return null;
                    }

                    @Override
                    public Object getCredentials() {
                        return null;
                    }

                    @Override
                    public boolean isAuthenticated() {
                        return true;
                    }

                    @Override
                    public void setAuthenticated(
                            boolean authenticated) {
                    }

                    @Override
                    public java.util.Collection<
                            ? extends org.springframework.security.core.GrantedAuthority>
                    getAuthorities() {
                        return java.util.List.of();
                    }
                };

        Perfil perfil =
                new Perfil(
                        "NuevoNick",
                        "Samurái Gamer",
                        "Minecraft");

        String vista =
                controller.guardarPerfil(
                        auth,
                        perfil);

        assertEquals(
                "redirect:/perfil",
                vista);
    }

    @Test
    void guardarPerfilDebeActualizarPerfil() {

        Authentication auth =
                new Authentication() {

                    @Override
                    public String getName() {
                        return "admin";
                    }

                    @Override
                    public Object getPrincipal() {
                        return null;
                    }

                    @Override
                    public Object getDetails() {
                        return null;
                    }

                    @Override
                    public Object getCredentials() {
                        return null;
                    }

                    @Override
                    public boolean isAuthenticated() {
                        return true;
                    }

                    @Override
                    public void setAuthenticated(
                            boolean authenticated) {
                    }

                    @Override
                    public java.util.Collection<
                            ? extends org.springframework.security.core.GrantedAuthority>
                    getAuthorities() {
                        return java.util.List.of();
                    }
                };

        Perfil perfil =
                new Perfil(
                        "GengarMaster",
                        "Mago Arcano",
                        "Valorant");

        controller.guardarPerfil(
                auth,
                perfil);

        Perfil actualizado =
                perfilService.obtenerPerfil(
                        "admin");

        assertEquals(
                "GengarMaster",
                actualizado.getNickname());
    }

    @Test
    void perfilDebeRetornarVistaPerfil() {

        Authentication auth =
                new Authentication() {

                    @Override
                    public String getName() {
                        return "admin";
                    }

                    @Override
                    public Object getPrincipal() {
                        return null;
                    }

                    @Override
                    public Object getDetails() {
                        return null;
                    }

                    @Override
                    public Object getCredentials() {
                        return null;
                    }

                    @Override
                    public boolean isAuthenticated() {
                        return true;
                    }

                    @Override
                    public void setAuthenticated(
                            boolean authenticated) {
                    }

                    @Override
                    public java.util.Collection<
                            ? extends org.springframework.security.core.GrantedAuthority>
                    getAuthorities() {
                        return java.util.List.of();
                    }
                };

        Model model =
                new ConcurrentModel();

        String vista =
                controller.perfil(
                        auth,
                        model);

        assertEquals(
                "perfil",
                vista);
    }
}