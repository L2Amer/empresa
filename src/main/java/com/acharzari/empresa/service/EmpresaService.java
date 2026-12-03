package com.acharzari.empresa.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.acharzari.empresa.model.Departamento;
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


    // Inyección por constructor: Spring pasa automáticamente el repositorio necesario.
    public EmpresaService(DepartamentoRepository departamentoRepository, EmpleadoRepository empleadoRepository,
            ProyectoRepository proyectoRepository, VehiculoEmpresaRepository vehiculoEmpresaRepository,
            AsignacionRepository asignacionRepository) {
        this.departamentoRepository = departamentoRepository;
        this.empleadoRepository = empleadoRepository;
        this.proyectoRepository = proyectoRepository;
        this.vehiculoEmpresaRepository = vehiculoEmpresaRepository;
        this.asignacionRepository = asignacionRepository;
    }

    // @Transactional(readOnly = true): mantiene abierta la sesión de Hibernate mientras dura el método
    // (evita LazyInitializationException al leer listas @OneToMany) y optimiza al ser solo lectura.
    @Transactional(readOnly = true)
    public void mostrarCostesMensuales() {
        for (Departamento d : departamentoRepository.findAll()) {
            System.out.println(d.getNombre() + " -> Coste mensual: " + d.costeMensualTotal() + " eur");
        }
    }
}
