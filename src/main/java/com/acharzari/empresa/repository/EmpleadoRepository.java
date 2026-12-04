package com.acharzari.empresa.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.acharzari.empresa.model.Empleado;
import com.acharzari.empresa.model.EmpleadoTemporal;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    
    /**
     * Solo los empleados temporales cuyo contrato vence en los próximos 30 días 
     * (Directanente la subclase EmpleadoTemporal)
     */
    @Query("SELECT e FROM EmpleadoTemporal e WHERE e.fechaFinContrato BETWEEN :hoy AND :limite")
    List<EmpleadoTemporal> findTemporalesProximoVencimiento(
        @Param("hoy") LocalDate hoy,
        @Param("limite") LocalDate limite
    );

    /**
     * (Directanente el Padre)
     */
    @Query("SELECT e FROM Empleado e WHERE TYPE(e) = EmpleadoTemporal AND e.fechaFinContrato BETWEEN :hoy AND :limite")
    List<EmpleadoTemporal> findTemporalesProximoVencimiento2(
        @Param("hoy") LocalDate hoy,
        @Param("limite") LocalDate limite
    );

    /**
     * Empleados que pasan de 40 horas semanales sumando todas sus asignaciones con HAVING.
     */
    @Query("SELECT e FROM Empleado e JOIN e.asignaciones a GROUP BY e HAVING SUM(a.horasSemanales) > 40")
    List<Empleado> findEmpleadosConMasDe40Horas();

    /**
     * Empleados que pasan de 40 horas semanales sumando todas sus asignaciones con SUBCONSULTA.
     */
    @Query("SELECT e FROM Empleado e WHERE (SELECT SUM(a.horasSemanales) FROM Asignacion a WHERE a.empleado = e) > 40")
    List<Empleado> findEmpleadosConMasDe40Horas2();
}
