package com.acharzari.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acharzari.empresa.model.Departamento;

public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {

}
