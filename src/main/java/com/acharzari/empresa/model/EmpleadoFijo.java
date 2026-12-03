package com.acharzari.empresa.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

// Ninguna lleva @Table porque todas comparten la tabla empleados.
@Entity
@DiscriminatorValue("FIJO")
public class EmpleadoFijo extends Empleado {

    @Column(name = "salario_anual")
    private BigDecimal salarioAnual;

    @Column(name = "numero_pagas")
    private Integer numPagas;

    @OneToOne
    @JoinColumn(name = "vehiculo_id", unique = true)
    private VehiculoEmpresa vehiculo;

    public BigDecimal getSalarioAnual() {
        return salarioAnual;
    }

    public void setSalarioAnual(BigDecimal salarioAnual) {
        this.salarioAnual = salarioAnual;
    }

    public Integer getNumPagas() {
        return numPagas;
    }

    public void setNumPagas(Integer numPagas) {
        this.numPagas = numPagas;
    }

    public VehiculoEmpresa getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(VehiculoEmpresa vehiculo) {
        this.vehiculo = vehiculo;
    }

    @Override
    public BigDecimal costeMensual() {
        if (salarioAnual == null || numPagas == null || numPagas == 0) {
            return BigDecimal.ZERO;
        }

        return salarioAnual.divide(BigDecimal.valueOf(numPagas), 2, RoundingMode.HALF_UP);

    }

    

}
