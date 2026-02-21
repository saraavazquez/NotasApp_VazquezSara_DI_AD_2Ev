package com.sara.model;

import jakarta.persistence.*;

// Entidad que representa a un alumno en la base de datos. Se mapea a la tabla "alumnos".
@Entity
@Table(name = "alumnos")
public class Alumno {

    // Clave primaria de la tabla
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Nombre del alumno
    private String nombre;

    //Constructor vacío obligatorio para Hibernate.
    public Alumno() {
    }

    // Constructor para crear un alumno con nombre.
    public Alumno(String nombre) {
        this.nombre = nombre;
    }

    // Getter del id
    public int getId() {
        return id;
    }

    // Getter del nombre
    public String getNombre() {
        return nombre;
    }

    // Setter del nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
