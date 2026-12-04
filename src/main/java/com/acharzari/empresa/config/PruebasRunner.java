package com.acharzari.empresa.config;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.acharzari.empresa.service.EmpresaService;

// @Component: le indica a Spring que gestione esta clase y cree su instancia automáticamente.
@Component
// @Order(2): garantiza que se ejecute DESPUÉS de DataLoader (@Order(1)), cuando los datos ya están en BD.
@Order(2)
// CommandLineRunner: Spring ejecuta automáticamente el método run() al terminar de arrancar la app.
public class PruebasRunner implements CommandLineRunner {

    private final EmpresaService empresaService;

    public PruebasRunner(EmpresaService empresaService) {
        this.empresaService = empresaService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println(" \n--- COSTOS MENSUALES --- ");
        empresaService.mostrarCostesMensuales();

        System.out.println(" \n--- EMPLEADOS TEMPORALES CUYO CONTRATO VENCE EN LOS PRÓXIMOS 30 DÍAS --- ");
        LocalDate hoy = LocalDate.now();
        LocalDate limite = hoy.plusDays(30);
        empresaService.mostrarEmpleadosTemporalesProximoVencimiento(hoy, limite);

        System.out.println(" \n--- EMPLEADOS QUE PASAN DE 40h SEMANALES SUMANDO TODAS SUS ASIGNACIONES --- ");
        empresaService.mostrarEmpleadosMasDe40Horas();

        System.out.println(" \n--- PROYECTOS EN LOS QUE HAY AL MENOS UN BECARIO ASIGNADO --- ");
        empresaService.mostrarProyectosConBecario();
    }

}
