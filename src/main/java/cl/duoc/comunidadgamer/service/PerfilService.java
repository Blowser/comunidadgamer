package cl.duoc.comunidadgamer.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import cl.duoc.comunidadgamer.entity.Perfil;

@Service
public class PerfilService {

    private final Map<String, Perfil> perfiles = new HashMap<>();

    public PerfilService() {

        perfiles.put(
                "user",
                new Perfil(
                        "user",
                        "Entrenador Pokémon",
                        "Pokémon TCG"));

        perfiles.put(
                "admin",
                new Perfil(
                        "admin",
                        "Samurái Gamer",
                        "League of Legends"));

        perfiles.put(
                "doctor",
                new Perfil(
                        "doctor",
                        "Mago Arcano",
                        "Valorant"));
    }

    public Perfil obtenerPerfil(String username) {

        return perfiles.get(username);
    }

    public void actualizarPerfil(
            String username,
            Perfil perfilActualizado) {

        perfiles.put(username, perfilActualizado);
    }

    public boolean existePerfil(String username) {

        return perfiles.containsKey(username);
    }
}