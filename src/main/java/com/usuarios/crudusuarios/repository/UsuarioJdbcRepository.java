package com.usuarios.crudusuarios.repository;

import com.usuarios.crudusuarios.model.Usuario;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Repository
public class UsuarioJdbcRepository {

    private final DataSource dataSource;

    public UsuarioJdbcRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Usuario guardarUsuario(Usuario usuario) {

        String sql = "INSERT INTO usuarios (nombre, correo, password) VALUES (?, ?, ?)";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, usuario.getNombre());
            preparedStatement.setString(2, usuario.getCorreo());
            preparedStatement.setString(3, usuario.getPassword());

            preparedStatement.executeUpdate();

            return usuario;

        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar el usuario", e);
        }
    }
}