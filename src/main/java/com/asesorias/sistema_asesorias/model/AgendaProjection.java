package com.asesorias.sistema_asesorias.model;

import java.time.LocalDate;
import java.time.LocalTime;

public interface AgendaProjection {
    String getNombreEstudiante();
    int getIdAsesoria();
    LocalDate getFecha();
    LocalTime getHoraInicio();
    LocalTime getHoraFin();
    String getNombreProfesor();
    String getEstado();
    String getComentario();
    Integer getValoracion();
}
