package com.olimpogym.olimpo.dto;

// Los datos que envía la pantalla de login: usuario y contraseña
public class LoginRequest {

    private String usuario;
    private String contrasena;

    public LoginRequest() {
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
