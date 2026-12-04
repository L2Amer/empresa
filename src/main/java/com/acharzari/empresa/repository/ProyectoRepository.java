package com.acharzari.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.acharzari.empresa.model.Proyecto;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
    /**
     * Proyectos en los que hay al menos un becario asignado.
     */
    @Query("SELECT DISTINCT p FROM Proyecto p JOIN p.asignaciones a WHERE TYPE(a.empleado) = Becario")
    List<Proyecto> findProyectosConBecario();
}
