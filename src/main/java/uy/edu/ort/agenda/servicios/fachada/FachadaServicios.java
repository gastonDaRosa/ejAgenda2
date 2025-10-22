package uy.edu.ort.agenda.servicios.fachada;

import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.agenda.dominio.Administrador;
import uy.edu.ort.agenda.dominio.Sesion;
import uy.edu.ort.agenda.dominio.TipoContacto;
import uy.edu.ort.agenda.dominio.Usuario;
import uy.edu.ort.agenda.excepciones.AgendaException;
import uy.edu.ort.agenda.servicios.ServicioAgenda;
import uy.edu.ort.agenda.servicios.ServicioUsuarios;

public class FachadaServicios {

    private static FachadaServicios instancia;
    private ServicioUsuarios sUsuarios;
    private ServicioAgenda sAgenda;

    private FachadaServicios() {
        sUsuarios = new ServicioUsuarios();
        sAgenda = new ServicioAgenda();
    }

    public static FachadaServicios getInstancia() {
        if (instancia == null) {
            instancia = new FachadaServicios();
        }
        return instancia;
    }

    public void agregar(Usuario usuario) {
        sUsuarios.agregar(usuario);
    }

    /* 
    public Usuario login(String nombre, String contrasenia) throws AgendaException {
        return sUsuarios.login(nombre, contrasenia);
    }
    */

    public void agregarTipoContacto(String nombre) {
        sAgenda.agregarTipoContacto(nombre);
    }

    public ArrayList<TipoContacto> getTiposContacto() {
        return sAgenda.getTiposContacto();
    }

    public void logout(Sesion sesion) {
        sAgenda.logout(sesion);
    }

    public Sesion loginAgenda(String nombre, String contrasenia) throws AgendaException {
        return sUsuarios.loginAgenda(nombre, contrasenia);
    }

    public Administrador loginAdministrador(String nombre, String contrasenia) throws AgendaException {
        return sUsuarios.loginAdministrador(nombre, contrasenia);
    }

    public List<Sesion> getSesiones() {
        return sAgenda.getSesiones();
    }   

    
}
