package com.asesorias.sistema_asesorias.repository;

import com.asesorias.sistema_asesorias.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Busca usuario por correo y contraseña (login)
    Usuario findByCorreoElectronicoAndContrasena(String correoElectronico, String contrasena);
}
