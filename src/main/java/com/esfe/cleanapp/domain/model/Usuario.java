package com.esfe.cleanapp.domain.model;

public class Usuario {
   private String Nombre;
   private String Email;
   private String Password;
   private Boolean Estado;

    public Usuario() {}

    public Usuario(String nombre, String email, String password, Boolean estado) {
        Nombre = nombre;
        Email = email;
        Password = password;
        Estado = estado;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public Boolean getEstado() {
        return Estado;
    }

    public void setEstado(Boolean estado) {
        Estado = estado;
    }
}
