package uy.edu.ort.agenda.servicios;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import uy.edu.ort.agenda.dominio.Administrador;
import uy.edu.ort.agenda.dominio.Sesion;
import uy.edu.ort.agenda.dominio.Usuario;
import uy.edu.ort.agenda.dominio.UsuarioAgenda;
import uy.edu.ort.agenda.excepciones.AgendaException;

public class ServicioUsuarios {
    private List<Usuario> usuarios;    
    
    public ServicioUsuarios() {
        this.usuarios = new ArrayList<>(); 
    }

    public void agregar(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Sesion loginAgenda(String nombre, String contrasenia) throws AgendaException{
        for (Usuario usuario : usuarios) {
            if (usuario.getNombre().equals(nombre) && usuario.esContrasenaValida(contrasenia)) {

                Sesion sesion = new Sesion( Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()), (UsuarioAgenda)usuario);
                ServicioAgenda sa = new ServicioAgenda();
                sa.agregar(sesion);
                return sesion;
            }
        }
        throw new AgendaException("Usuario y/o contraseña incorrectos");
    }

    public Administrador loginAdministrador(String nombre, String contrasenia) throws AgendaException{
        for (Usuario usuario : usuarios) {
            if (usuario.getNombre().equals(nombre) && usuario.esContrasenaValida(contrasenia)) {
                return (Administrador)usuario;
            }
        }
        throw new AgendaException("Usuario y/o contraseña incorrectos");
    }

}
