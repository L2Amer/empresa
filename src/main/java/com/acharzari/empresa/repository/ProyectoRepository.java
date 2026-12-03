package com.acharzari.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acharzari.empresa.model.Proyecto;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {

}
