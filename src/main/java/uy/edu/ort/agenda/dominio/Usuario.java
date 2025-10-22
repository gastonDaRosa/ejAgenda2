package uy.edu.ort.agenda.dominio;

import lombok.Getter;

public abstract class Usuario {
    @Getter
    private Agenda agenda;
    @Getter
    private String nombre;
    @Getter
    private String nombreCompleto;

    private String contrasenia;

    public boolean esContrasenaValida(String contrasenia) {
        return this.contrasenia.equals(contrasenia);
    }

    public Usuario(String nombre, String contrasenia, String nombreCompleto) {
        this.nombre = nombre;
        this.contrasenia = contrasenia;
        this.agenda = new Agenda();
        this.nombreCompleto = nombreCompleto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Agenda getAgenda() {
        return agenda;
    }

    @Override
    public String toString() {
        return nombreCompleto;
    }
}
