package com.Pendientes.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "materias")
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String colorHex;
    
    @Column(columnDefinition = "TEXT") // IMPORTANTE: Para guardar las notas
    private String notas;

    @OneToMany(mappedBy = "materia", cascade = CascadeType.ALL)
    private List<Tarea> tareas;

    public Materia() {}

    public Materia(String nombre, String colorHex) {
        this.nombre = nombre;
        this.colorHex = colorHex;
    }

    // --- GETTERS Y SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getColorHex() { return colorHex; }
    public void setColorHex(String colorHex) { this.colorHex = colorHex; }
    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }
    public List<Tarea> getTareas() { return tareas; }
    public void setTareas(List<Tarea> tareas) { this.tareas = tareas; }
}