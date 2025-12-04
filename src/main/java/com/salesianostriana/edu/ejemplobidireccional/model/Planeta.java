package com.salesianostriana.edu.ejemplobidireccional.model;

import jakarta.persistence.GenerationType;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "planetas")
public class Planeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String nombre;

    private String tipo;

    @OneToMany(mappedBy = "planeta",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private Set<Observacion> observaciones = new HashSet<>();

    public Planeta() {
    }

    public Planeta(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public void agregarObservacion(Observacion obs) {
        observaciones.add(obs);
        obs.setPlaneta(this);
    }

    public void removerObservacion(Observacion obs) {
        observaciones.remove(obs);
        obs.setPlaneta(null);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Set<Observacion> getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(Set<Observacion> observaciones) {
        this.observaciones = observaciones;
    }
}