package cl.duoc.comunidadgamer.entity;

public class Perfil {

    private String nickname;
    private String avatar;
    private String juegoFavorito;

    public Perfil() {
    }

    public Perfil(
        String nickname,
        String avatar,
        String juegoFavorito) {

        this.nickname = nickname;
        this.avatar = avatar;
        this.juegoFavorito = juegoFavorito;
    }

    
    // getters y setters
    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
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