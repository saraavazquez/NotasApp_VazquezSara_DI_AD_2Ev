package com.sara.model;

import jakarta.persistence.*;

// Entidad que representa un módulo o asignatura. Se mapea a la tabla "modulos" en la base de datos.

@Entity
@Table(name = "modulos")
public class Modulo {

    // Clave primaria de la tabla
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Nombre del módulo
    private String nombre;

    // Constructor vacío obligatorio para Hibernate.

    public Modulo() {
    }

    // Constructor para crear un módulo con nombre.

    public Modulo(String nombre) {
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
