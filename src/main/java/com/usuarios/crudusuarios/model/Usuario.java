package com.usuarios.crudusuarios.model;

import jakarta.persistence.*;

@Entity //Le dice a Spring Boot que esta clase representa una entidad de la base de datos.
@Table(name = "usuarios") //Indica que la tabla se llamará usuarios.
public class Usuario {

    @Id //Indica cuál es la llave primaria.
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Hace que el ID se genere automáticamente.
    private Long id;

    private String nombre;

    private String correo;

    private String password;

    // Getter y Setter del ID
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Getter y Setter del nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter y Setter del correo
    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // Getter y Setter de la contraseña
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}