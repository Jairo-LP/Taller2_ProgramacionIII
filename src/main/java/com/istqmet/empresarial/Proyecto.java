package com.istqmet.empresarial;

import jakarta.persistence.*;

import javax.annotation.processing.Generated;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "proyecto")
public class Proyecto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 75)
    private String nombre;

    @Column(length = 200)
    private String descripcion;

    @Column(nullable = false)
    private Double presupuesto;

    //n:m con empleados
    @ManyToMany(mappeBy = "proyectos")
    private Set<Empleado> empleados = new HashSet<>();

    public Proyecto(){}
    public Proyecto(String nombre, String descripcion, double presupuesto){
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.presupuesto = presupuesto;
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
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public Double getPresupuesto() {
        return presupuesto;
    }
    public void setPresupestos(Double presupesto) {
        this.presupuesto = presupuesto;
    }
    public Set<Empleado> getEmpleados() {
        return empleados;
    }
    public void setEmpleados(Set<Empleado> empleados) {
        this.empleados = empleados;
    }

    }
}
