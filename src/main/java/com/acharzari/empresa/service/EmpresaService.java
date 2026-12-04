package com.acharzari.empresa.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.acharzari.empresa.model.Asignacion;
import com.acharzari.empresa.model.Departamento;
import com.acharzari.empresa.model.Empleado;
import com.acharzari.empresa.model.EmpleadoTemporal;
import com.acharzari.empresa.model.Proyecto;
import com.acharzari.empresa.repository.AsignacionRepository;
import com.acharzari.empresa.repository.DepartamentoRepository;
import com.acharzari.empresa.repository.EmpleadoRepository;
import com.acharzari.empresa.repository.ProyectoRepository;
import com.acharzari.empresa.repository.VehiculoEmpresaRepository;

/*  @Service: marca esta clase como capa de lógica de negocio (no se ejecuta sola al arrancar; hay que llamarla).
 *  En este caso se ejecuta en PruebasRunner que es una clase auxiliar para ejecutar pruebas.
 */
@Service
public class EmpresaService {
    private final DepartamentoRepository departamentoRepository;
    private final EmpleadoRepository empleadoRepository;
    private final ProyectoRepository proyectoRepository;
    private final VehiculoEmpresaRepository vehiculoEmpresaRepository;
    private final AsignacionRepository asignacionRepository;

    // Inyección por constructor: Spring pasa automáticamente el repositorio
    // necesario.
    public EmpresaService(DepartamentoRepository departamentoRepository, EmpleadoRepository empleadoRepository,
            ProyectoRepository proyectoRepository, VehiculoEmpresaRepository vehiculoEmpresaRepository,
            AsignacionRepository asignacionRepository) {
        this.departamentoRepository = departamentoRepository;
        this.empleadoRepository = empleadoRepository;
        this.proyectoRepository = proyectoRepository;
        this.vehiculoEmpresaRepository = vehiculoEmpresaRepository;
        this.asignacionRepository = asignacionRepository;
    }

    // @Transactional(readOnly = true): mantiene abierta la sesión de Hibernate
    // mientras dura el método
    // (evita LazyInitializationException al leer listas @OneToMany) y optimiza al
    // ser solo lectura.
    @Transactional(readOnly = true)
    public void mostrarCostesMensuales() {
        for (Departamento d : departamentoRepository.findAll()) {
            System.out.println(d.getNombre() + " -> Coste mensual: " + d.costeMensualTotal() + " eur");
        }
    }

    @Transactional(readOnly = true)
    public void mostrarEmpleadosTemporalesProximoVencimiento(LocalDate hoy, LocalDate limite) {
        for (EmpleadoTemporal eT : empleadoRepository.findTemporalesProximoVencimiento(hoy, limite)) {
            System.out.println(eT.getNombreCompleto() + " -> Fin contrato: " + eT.getFechaFinContrato());
        }
    }

    @Transactional(readOnly = true)
    public void mostrarEmpleadosMasDe40Horas() {
        for (Empleado e : empleadoRepository.findEmpleadosConMasDe40Horas()) {

            int totalHoras = 0;

            for (Asignacion a : e.getAsignaciones()) {
                totalHoras += a.getHorasSemanales();
            }

            System.out.println(e.getNombreCompleto() + " -> " + totalHoras + " h/semana");
        }
    }

    @Transactional(readOnly = true)
    public void mostrarProyectosConBecario() {
        for (Proyecto p : proyectoRepository.findProyectosConBecario()) {
            System.out.println(p.getCodigo() + " - " + p.getNombre());
        }
    }
}
