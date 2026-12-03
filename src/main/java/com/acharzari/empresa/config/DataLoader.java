package com.acharzari.empresa.config;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.acharzari.empresa.model.Asignacion;
import com.acharzari.empresa.model.Becario;
import com.acharzari.empresa.model.Departamento;
import com.acharzari.empresa.model.EmpleadoFijo;
import com.acharzari.empresa.model.EmpleadoTemporal;
import com.acharzari.empresa.model.Proyecto;
import com.acharzari.empresa.model.RolProyecto;
import com.acharzari.empresa.model.Ubicacion;
import com.acharzari.empresa.model.VehiculoEmpresa;
import com.acharzari.empresa.repository.AsignacionRepository;
import com.acharzari.empresa.repository.DepartamentoRepository;
import com.acharzari.empresa.repository.EmpleadoRepository;
import com.acharzari.empresa.repository.ProyectoRepository;
import com.acharzari.empresa.repository.VehiculoEmpresaRepository;

// @Component: Spring detecta y gestiona esta clase automáticamente.
@Component
// @Order(1): se ejecuta el primero al arrancar, antes que PruebasRunner (@Order(2)).
@Order(1)
public class DataLoader implements CommandLineRunner {

    private final DepartamentoRepository departamentoRepository;
    private final VehiculoEmpresaRepository vehiculoRepository;
    private final EmpleadoRepository empleadoRepository;
    private final ProyectoRepository proyectoRepository;
    private final AsignacionRepository asignacionRepository;

    public DataLoader(
            DepartamentoRepository departamentoRepository,
            VehiculoEmpresaRepository vehiculoRepository,
            EmpleadoRepository empleadoRepository,
            ProyectoRepository proyectoRepository,
            AsignacionRepository asignacionRepository) {
        this.departamentoRepository = departamentoRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.empleadoRepository = empleadoRepository;
        this.proyectoRepository = proyectoRepository;
        this.asignacionRepository = asignacionRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (departamentoRepository.count() > 0) {
            System.out.println("La base de datos ya contiene datos de prueba.");
            return;
        }

        // 1. Departamentos
        Departamento devWeb = new Departamento();
        devWeb.setNombre("Desarrollo Web");
        devWeb.setUbicacion(Ubicacion.PLANTA_1);
        devWeb.setPresupuesto(new BigDecimal("180000.00"));
        departamentoRepository.save(devWeb);

        Departamento sistemas = new Departamento();
        sistemas.setNombre("Sistemas");
        sistemas.setUbicacion(Ubicacion.PLANTA_2);
        sistemas.setPresupuesto(new BigDecimal("120000.00"));
        departamentoRepository.save(sistemas);

        // 2. Vehículos de empresa
        VehiculoEmpresa coche1 = new VehiculoEmpresa();
        coche1.setMatricula("1234ABC");
        coche1.setMarca("Toyota");
        coche1.setModelo("Corolla");
        vehiculoRepository.save(coche1);

        VehiculoEmpresa coche2 = new VehiculoEmpresa();
        coche2.setMatricula("5678XYZ");
        coche2.setMarca("Seat");
        coche2.setModelo("León");
        vehiculoRepository.save(coche2);

        // 3. Empleados (jefe primero para mantener la jerarquía)
        EmpleadoFijo directora = new EmpleadoFijo();
        directora.setDni("11111111A");
        directora.setNombreCompleto("Ana López García");
        directora.setCorreo("ana.lopez@empresa.com");
        directora.setFechaContratacion(LocalDate.of(2020, 3, 1));
        directora.getTelefonos().add("600111222");
        directora.getTelefonos().add("910111222");
        directora.setDepartamento(devWeb);
        directora.setJefe(null);
        directora.setSalarioAnual(new BigDecimal("48000.00"));
        directora.setNumPagas(14);
        directora.setVehiculo(coche1);
        empleadoRepository.save(directora);

        EmpleadoFijo responsable = new EmpleadoFijo();
        responsable.setDni("22222222B");
        responsable.setNombreCompleto("Carlos Ruiz Martín");
        responsable.setCorreo("carlos.ruiz@empresa.com");
        responsable.setFechaContratacion(LocalDate.of(2022, 6, 15));
        responsable.getTelefonos().add("600333444");
        responsable.setDepartamento(devWeb);
        responsable.setJefe(directora);
        responsable.setSalarioAnual(new BigDecimal("36000.00"));
        responsable.setNumPagas(14);
        responsable.setVehiculo(coche2);
        empleadoRepository.save(responsable);

        EmpleadoTemporal temporal = new EmpleadoTemporal();
        temporal.setDni("33333333C");
        temporal.setNombreCompleto("Luis Pérez Sánchez");
        temporal.setCorreo("luis.perez@empresa.com");
        temporal.setFechaContratacion(LocalDate.of(2026, 6, 1));
        temporal.getTelefonos().add("600555666");
        temporal.setDepartamento(sistemas);
        temporal.setJefe(responsable);
        temporal.setPrecioHora(new BigDecimal("18.50"));
        temporal.setFechaFinContrato(LocalDate.now().plusDays(15));
        empleadoRepository.save(temporal);

        Becario becario = new Becario();
        becario.setDni("44444444D");
        becario.setNombreCompleto("Sara Gil Torres");
        becario.setCorreo("sara.gil@empresa.com");
        becario.setFechaContratacion(LocalDate.of(2026, 9, 15));
        becario.getTelefonos().add("600777888");
        becario.setDepartamento(devWeb);
        becario.setJefe(responsable);
        becario.setCentroEstudios("IES Valle del Jerte");
        becario.setTutorAcademico("Marta Gómez");
        becario.setHorasPracticas(400);
        empleadoRepository.save(becario);

        // 4. Proyectos
        Proyecto portal = new Proyecto();
        portal.setCodigo("PRJ-2026-01");
        portal.setNombre("Portal Clientes");
        portal.setCliente("Tech Iberia S.L.");
        portal.setFechaInicio(LocalDate.of(2026, 1, 15));
        portal.setFechaFin(null);
        portal.setPresupuesto(new BigDecimal("65000.00"));
        portal.setDepartamento(devWeb);
        proyectoRepository.save(portal);

        Proyecto migracion = new Proyecto();
        migracion.setCodigo("PRJ-2026-02");
        migracion.setNombre("Migración Cloud");
        migracion.setCliente("Logística Norte");
        migracion.setFechaInicio(LocalDate.of(2026, 3, 1));
        migracion.setFechaFin(LocalDate.of(2026, 12, 20));
        migracion.setPresupuesto(new BigDecimal("42000.00"));
        migracion.setDepartamento(sistemas);
        proyectoRepository.save(migracion);

        // 5. Asignaciones (clave compuesta con @EmbeddedId + @MapsId)
        asignacionRepository.save(crearAsignacion(responsable, portal, RolProyecto.JEFE_PROYECTO, 25, LocalDate.of(2026, 1, 15)));
        asignacionRepository.save(crearAsignacion(responsable, migracion, RolProyecto.ANALISTA, 20, LocalDate.of(2026, 3, 1)));
        asignacionRepository.save(crearAsignacion(temporal, migracion, RolProyecto.DESARROLLADOR, 35, LocalDate.of(2026, 6, 1)));
        asignacionRepository.save(crearAsignacion(becario, portal, RolProyecto.QA, 20, LocalDate.of(2026, 9, 20)));

        System.out.println("Datos de prueba insertados correctamente.");
    }

    private Asignacion crearAsignacion(
            com.acharzari.empresa.model.Empleado empleado,
            Proyecto proyecto,
            RolProyecto rol,
            Integer horasSemanales,
            LocalDate fechaAsignacion) {
        Asignacion asignacion = new Asignacion();
        asignacion.setEmpleado(empleado);
        asignacion.setProyecto(proyecto);
        asignacion.setRolProyecto(rol);
        asignacion.setHorasSemanales(horasSemanales);
        asignacion.setFechaAsignacion(fechaAsignacion);
        return asignacion;
    }
}
