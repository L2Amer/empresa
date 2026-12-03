package com.acharzari.empresa.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity 
@DiscriminatorValue("TEMPORAL")
public class EmpleadoTemporal extends Empleado {

    @Column(name = "precio_hora")
    private BigDecimal precioHora;

    @Column(name = "fecha_fin_contrato")
    private LocalDate fechaFinContrato;

    public BigDecimal getPrecioHora() {
        return precioHora;
    }

    public void setPrecioHora(BigDecimal precioHora) {
        this.precioHora = precioHora;
    }

    public LocalDate getFechaFinContrato() {
        return fechaFinContrato;
    }

    public void setFechaFinContrato(LocalDate fechaFinContrato) {
        this.fechaFinContrato = fechaFinContrato;
    }

    @Override
    public BigDecimal costeMensual() {
        if (precioHora == null) {
            return BigDecimal.ZERO;
        }

        return precioHora.multiply(BigDecimal.valueOf(160));
    }
}
