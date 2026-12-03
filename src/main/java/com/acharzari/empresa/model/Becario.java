package com.acharzari.empresa.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity 
@DiscriminatorValue("BECARIO")
public class Becario extends Empleado {
    
    @Column(name = "centro_estudios")
    private String centroEstudios;

    @Column(name = "tutor_academico")
    private String tutorAcademico;

    @Column(name = "horas_practicas")
    private Integer horasPracticas;

    public String getCentroEstudios() {
        return centroEstudios;
    }

    public void setCentroEstudios(String centroEstudios) {
        this.centroEstudios = centroEstudios;
    }

    public String getTutorAcademico() {
        return tutorAcademico;
    }

    public void setTutorAcademico(String tutorAcademico) {
        this.tutorAcademico = tutorAcademico;
    }

    public Integer getHorasPracticas() {
        return horasPracticas;
    }

    public void setHorasPracticas(Integer horasPracticas) {
        this.horasPracticas = horasPracticas;
    }

    @Override
    public BigDecimal costeMensual() {
        return BigDecimal.ZERO;
    }

    
}
