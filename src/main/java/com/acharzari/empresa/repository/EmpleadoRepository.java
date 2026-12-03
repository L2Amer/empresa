package com.acharzari.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acharzari.empresa.model.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

}
