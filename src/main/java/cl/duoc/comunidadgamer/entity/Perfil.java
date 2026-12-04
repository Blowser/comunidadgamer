package cl.duoc.comunidadgamer.entity;

public class Perfil {

    private String username;
    private String avatar;
    private String juegoFavorito;

    public Perfil() {
    }

    public Perfil(
        String username,
        String avatar,
        String juegoFavorito) {

        this.username = username;
        this.avatar = avatar;
        this.juegoFavorito = juegoFavorito;
    }

    
    // getters y setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getJuegoFavorito() {
        return juegoFavorito;
    }

    public void setJuegoFavorito(String juegoFavorito) {
        this.juegoFavorito = juegoFavorito;
    }



    
}