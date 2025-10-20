package uy.edu.ort.agenda.servicios;

import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.agenda.dominio.Usuario;
import uy.edu.ort.agenda.excepciones.AgendaException;

public class ServicioUsuarios {
    private List<Usuario> usuarios;
    
    public ServicioUsuarios() {
        this.usuarios = new ArrayList<>();
    }

    public void agregar(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Usuario login(String nombre, String contrasenia) throws AgendaException{
        for (Usuario usuario : usuarios) {
            if (usuario.getNombre().equals(nombre) && usuario.esContrasenaValida(contrasenia)) {
                return usuario;
            }
        }
        throw new AgendaException("Usuario y/o contraseña incorrectos");
    }
}
