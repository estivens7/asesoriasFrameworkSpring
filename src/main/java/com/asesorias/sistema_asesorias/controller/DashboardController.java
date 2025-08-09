package com.asesorias.sistema_asesorias.controller;

import com.asesorias.sistema_asesorias.model.AgendaProjection;
import com.asesorias.sistema_asesorias.repository.AsesoriaRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    private final AsesoriaRepository asesoriaRepository;

    public DashboardController(AsesoriaRepository asesoriaRepository) {
        this.asesoriaRepository = asesoriaRepository;
    }

    @GetMapping("/dashboard")
    public String mostrarDashboard(Model model, HttpSession session) {
        Integer idEstudiante = (Integer) session.getAttribute("usuarioId"); // Recupera id desde sesión

        if (idEstudiante == null) {
            // Si no hay usuario logueado, redirige al login
            return "redirect:/";
        }

        List<AgendaProjection> agendas = asesoriaRepository.findAgendaByEstudianteId(idEstudiante);
        model.addAttribute("agendas", agendas);
        return "dashboard";
    }

}
