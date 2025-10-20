package uy.edu.ort.agenda.controladores;

import java.util.List;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import uy.edu.ort.agenda.dominio.Usuario;
import uy.edu.ort.agenda.excepciones.AgendaException;
import uy.edu.ort.agenda.servicios.fachada.FachadaServicios;
import uy.edu.ort.agenda.utils.Respuesta;

@RestController
@RequestMapping("/acceso")
public class ControladorLogin {
    
    @PostMapping("/login")
    public List<Respuesta> login(HttpSession sesionHttp, @RequestParam String nombre, @RequestParam String contrasenia) throws AgendaException {

        Usuario usuarioLogueado  = FachadaServicios.getInstancia().login(nombre, contrasenia);
        sesionHttp.setAttribute("usuarioAgenda", usuarioLogueado);
        return Respuesta.lista(new Respuesta("loginExitoso", "menu.html"));
    }
}
