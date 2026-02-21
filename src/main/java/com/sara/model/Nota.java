package com.sara.model;

import jakarta.persistence.*;

/* Entidad que representa la nota de un alumno en un módulo.
 Esta tabla actúa como relación entre:
  - Alumno
  - Módulo
 */
@Entity
@Table(name = "notas")
public class Nota {

    // Clave primaria de la tabla
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Valor numérico de la nota
    private double valor;

    // Relación ManyToOne con Alumno. Muchas notas pueden pertenecer a un mismo alumno.

    @ManyToOne
    @JoinColumn(name = "alumno_id")
    private Alumno alumno;

    // Relación ManyToOne con Módulo. Muchas notas pueden pertenecer a un mismo módulo.

    @ManyToOne
    @JoinColumn(name = "modulo_id")
    private Modulo modulo;

    // Constructor vacío obligatorio para Hibernate.

    public Nota() {
    }

    // Constructor para crear una nota con sus relaciones.

    public Nota(double valor, Alumno alumno, Modulo modulo) {
        this.valor = valor;
        this.alumno = alumno;
        this.modulo = modulo;
    }

    // Getter del id
    public int getId() {
        return id;
    }

    // Getter del valor de la nota
    public double getValor() {
        return valor;
    }

    // Setter del valor de la nota
    public void setValor(double valor) {
        this.valor = valor;
    }

    // Getter del alumno asociado
    public Alumno getAlumno() {
        return alumno;
    }

    // Getter del módulo asociado
    public Modulo getModulo() {
        return modulo;
    }

    // Setter del alumno
    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    // Setter del módulo
    public void setModulo(Modulo modulo) {
        this.modulo = modulo;
    }
}
