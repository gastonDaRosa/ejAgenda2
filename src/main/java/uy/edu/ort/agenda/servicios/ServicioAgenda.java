package uy.edu.ort.agenda.servicios;

import java.util.ArrayList;
import java.util.List;

import uy.edu.ort.agenda.dominio.Sesion;
import uy.edu.ort.agenda.dominio.TipoContacto;

public class ServicioAgenda {

    private ArrayList<TipoContacto> tiposContacto = new ArrayList<TipoContacto> ();
    private ArrayList<Sesion> sesiones;
    
    public ServicioAgenda(){
        sesiones = new ArrayList<Sesion>();
    }

    public void agregarTipoContacto(String nombre){
        tiposContacto.add(new TipoContacto(nombre));
    }

    public ArrayList<TipoContacto> getTiposContacto() {
        return tiposContacto;
    }

    //Sesion

    public void agregar(Sesion sesion) {
        sesiones.add(sesion);
    }

    public List<Sesion> getSesiones() {
        return sesiones;
    }

    public void logout(Sesion sesion) {
        for (Sesion actual : sesiones) {
            if(actual.getUsuario().getNombre() == sesion.getUsuario().getNombre()){
                sesiones.remove(actual);
            }
        };
    } 

}
