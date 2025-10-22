package uy.edu.ort.agenda.dominio;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Sesion {

    private Date fecha;
    private UsuarioAgenda usuario;

    public Sesion(Date fecha, UsuarioAgenda usu) {
        this.fecha = fecha;
        this.usuario = usu;
    }
    
    
    
}
