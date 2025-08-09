package com.asesorias.sistema_asesorias.repository;

import com.asesorias.sistema_asesorias.model.AgendaProjection;
import com.asesorias.sistema_asesorias.model.Asesoria; // tu entidad real
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AsesoriaRepository extends JpaRepository<Asesoria, Integer> {

    @Query(value = """
        SELECT 
            u.nombre AS nombreEstudiante,
            a.id_asesoria AS idAsesoria,
            h.fecha,
            h.hora_inicio AS horaInicio,
            h.hora_fin AS horaFin,
            p_u.nombre AS nombreProfesor,
            a.estado,
            a.comentario,
            a.valoracion
        FROM asesoria a
        JOIN estudiante e ON a.id_estudiante = e.id_estudiante
        JOIN usuario u ON e.id_usuario = u.id_usuario
        JOIN horario h ON a.id_horario = h.id_horario
        JOIN profesor p ON h.id_profesor = p.id_profesor
        JOIN usuario p_u ON p.id_usuario = p_u.id_usuario
        WHERE e.id_estudiante = :idEstudiante
        """, nativeQuery = true)
    List<AgendaProjection> findAgendaByEstudianteId(@Param("idEstudiante") int idEstudiante);
}
