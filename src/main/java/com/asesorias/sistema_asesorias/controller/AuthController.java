package com.asesorias.sistema_asesorias.controller;

import com.asesorias.sistema_asesorias.model.Usuario;
import com.asesorias.sistema_asesorias.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;

    public AuthController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping("/login")
    public String login(@RequestParam("correoElectronico") String correoElectronico,
                        @RequestParam("contrasena") String contrasena,
                        HttpSession session) {

        Usuario usuario = usuarioRepository.findByCorreoElectronicoAndContrasena(correoElectronico, contrasena);

        if (usuario != null) {
            session.setAttribute("usuarioId", usuario.getId());
            return "redirect:/dashboard"; // Redirige al dashboard
        } else {
            return "redirect:/?error=true"; // Redirige al login con error
        }
    }
}
