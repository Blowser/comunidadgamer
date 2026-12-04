package cl.duoc.comunidadgamer.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import cl.duoc.comunidadgamer.entity.Perfil;
import cl.duoc.comunidadgamer.service.PerfilService;

@Controller
public class PerfilController {

    private final PerfilService perfilService;

    public PerfilController(
            PerfilService perfilService) {

        this.perfilService = perfilService;
    }

    @GetMapping("/perfil")
    public String perfil(
            Authentication authentication,
            Model model) {

        String username =
                authentication.getName();

        Perfil perfil =
                perfilService.obtenerPerfil(
                        username);

        model.addAttribute(
                "perfil",
                perfil);

        return "perfil";
    }

    @PostMapping("/perfil")
    public String guardarPerfil(
            Authentication authentication,
            @ModelAttribute Perfil perfil) {

        String username =
                authentication.getName();

        perfilService.actualizarPerfil(
                username,
                perfil);

        return "redirect:/perfil";
    }
}