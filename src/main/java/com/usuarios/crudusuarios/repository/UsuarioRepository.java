package com.usuarios.crudusuarios.repository;

import com.usuarios.crudusuarios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

// Esta interfaz permite realizar operaciones con la tabla usuarios
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}