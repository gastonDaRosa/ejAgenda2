package uy.edu.ort.agenda.dtos;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
import uy.edu.ort.agenda.dominio.Sesion;

@Getter
@Setter
public class SesionDto {
    private String usuario;
    private String nombreCompleto;
    private String fecha;

    public SesionDto(Sesion sesion) {
        this.usuario = sesion.getUsuario().getNombre();
        this.nombreCompleto = sesion.getUsuario().getNombreCompleto();
        this.fecha = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(sesion.getFecha());
    }

    public static List<SesionDto> listaSesionesDto(List<Sesion> sesiones) {
        List<SesionDto> sesionDtos = new ArrayList<>();
        for(Sesion sesion : sesiones){
            sesionDtos.add(new SesionDto(sesion));
        }
        return sesionDtos;
    }

    
    
}
