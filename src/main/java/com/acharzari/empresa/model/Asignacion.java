package com.acharzari.empresa.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "asignaciones")
public class Asignacion {

    @EmbeddedId
    private AsignacionId id = new AsignacionId();

    @Enumerated(EnumType.STRING)
    @Column(name = "rol_proyecto", nullable = false)
    private RolProyecto rolProyecto;

    @Column(name = "horas_semanales", nullable = false)
    private Integer horasSemanales;

    @Column(name = "fecha_asignacion", nullable = false)
    private LocalDate fechaAsignacion;

    @ManyToOne
    @MapsId("empleadoId") // enlaza con AsignacionId.empleadoId
    @JoinColumn(name = "empleado_id")
    private Empleado empleado;

    @ManyToOne
    @MapsId("proyectoId") // enlaza con AsignacionId.proyectoId
    @JoinColumn(name = "proyecto_id")
    private Proyecto proyecto;

    public AsignacionId getId() {
        return id;
    }

    public void setId(AsignacionId id) {
        this.id = id;
    }

    public RolProyecto getRolProyecto() {
        return rolProyecto;
    }

    public void setRolProyecto(RolProyecto rolProyecto) {
        this.rolProyecto = rolProyecto;
    }

    public Integer getHorasSemanales() {
        return horasSemanales;
    }

    public void setHorasSemanales(Integer horasSemanales) {
        this.horasSemanales = horasSemanales;
    }


    public Proyecto getProyecto() {
        return proyecto;
    }

    public void setProyecto(Proyecto proyecto) {
        this.proyecto = proyecto;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public LocalDate getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(LocalDate fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    
}
