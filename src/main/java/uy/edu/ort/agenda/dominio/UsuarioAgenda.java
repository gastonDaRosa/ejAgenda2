package uy.edu.ort.agenda.dominio;

import java.util.ArrayList;

import lombok.Getter;
import lombok.Setter;
import uy.edu.ort.agenda.excepciones.AgendaException;

public class UsuarioAgenda extends Usuario {

    @Getter
    @Setter
    private Agenda agenda;

    public UsuarioAgenda(String nombre, String contrasenia, String nombreCompleto) {
        super(nombre, contrasenia, nombreCompleto);
        this.agenda = new Agenda();
    }

    public boolean agregarAgenda(Contacto c) throws AgendaException{
        if(c != null){
            agenda.agregar(c);
            return true;
        }
        throw new AgendaException("Contacto no existe");
    }

    

    
    
}
