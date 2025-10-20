package uy.edu.ort.agenda.controladores;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

import jakarta.servlet.http.HttpSession;
import uy.edu.ort.agenda.dominio.Usuario;
import uy.edu.ort.agenda.utils.Respuesta;

@RestController
@RequestMapping("/menu")        
public class ControladorMenu {
    @GetMapping("/vistaConectada")
    public List<Respuesta> inicializarVista(@SessionAttribute(name = "usuarioAgenda", required=false) Usuario usuario){
        if (usuario == null) {
             // Manejar el caso en que el usuario no está en la sesión pide redireccionar a la página de login
             return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "login.html"));
         }
         return Respuesta.lista(new Respuesta("nombreCompleto", usuario.getNombreCompleto()));
        
    }

    @PostMapping("/logout")
    public List<Respuesta> logout(HttpSession sesionHttp) {
        Usuario usuario = (Usuario) sesionHttp.getAttribute("usuarioAgenda");
        if (usuario != null) {
            sesionHttp.removeAttribute("usuarioAgenda");
            sesionHttp.invalidate();
        }
        return Respuesta.lista(new Respuesta("usuarioNoAutenticado", "login.html"));
    }

}
