package com.acharzari.empresa.model;

import java.io.Serializable;

import jakarta.persistence.Embeddable;

/**
 * AsignacionId
 */
@Embeddable
public class AsignacionId implements Serializable {
    private Long empleadoId;
    private Long proyectoId;

    public AsignacionId() {
    }

    public AsignacionId(Long empleadoId, Long proyectoId) {
        this.empleadoId = empleadoId;
        this.proyectoId = proyectoId;
    }

    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((empleadoId == null) ? 0 : empleadoId.hashCode());
        result = prime * result + ((proyectoId == null) ? 0 : proyectoId.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        AsignacionId other = (AsignacionId) obj;
        if (empleadoId == null) {
            if (other.empleadoId != null)
                return false;
        } else if (!empleadoId.equals(other.empleadoId))
            return false;
        if (proyectoId == null) {
            if (other.proyectoId != null)
                return false;
        } else if (!proyectoId.equals(other.proyectoId))
            return false;
        return true;
    }

    public Long getEmpleadoId() {
        return empleadoId;
    }

    public void setEmpleadoId(Long empleadoId) {
        this.empleadoId = empleadoId;
    }

    public Long getProyectoId() {
        return proyectoId;
    }

    public void setProyectoId(Long proyectoId) {
        this.proyectoId = proyectoId;
    }

    
}
