package com.acharzari.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acharzari.empresa.model.Asignacion;
import com.acharzari.empresa.model.AsignacionId;

public interface AsignacionRepository extends JpaRepository<Asignacion, AsignacionId> {

}
