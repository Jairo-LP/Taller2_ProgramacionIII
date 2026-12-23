package com.istqmet.empresarial;

import jakarta.persistence.*;

@Entity
@Table(name = "credencial")
public class Credencial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String codigoTarjeta;

    @Column(nullable = false, length = 50)
    private String nivelAcceso;

    @Column(nullable = false)
    private Boolean activa = true;

    // 1:1 con Empleado (lado dueno con FK unica)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false, unique = true)
    private Empleado empleado;

    public Credencial() {}

    public Credencial(String codigoTarjeta, String nivelAcceso, Boolean activa, Empleado empleado) {
        this.codigoTarjeta = codigoTarjeta;
        this.nivelAcceso = nivelAcceso;
        this.activa = activa != null ? activa : true;
        this.empleado = empleado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigoTarjeta() { return codigoTarjeta; }
    public void setCodigoTarjeta(String codigoTarjeta) { this.codigoTarjeta = codigoTarjeta; }

    public String getNivelAcceso() { return nivelAcceso; }
    public void setNivelAcceso(String nivelAcceso) { this.nivelAcceso = nivelAcceso; }

    public Boolean getActiva() { return activa; }
    public void setActiva(Boolean activa) { this.activa = activa; }

    public Empleado getEmpleado() { return empleado; }
    public void setEmpleado(Empleado empleado) { this.empleado = empleado; }
}
