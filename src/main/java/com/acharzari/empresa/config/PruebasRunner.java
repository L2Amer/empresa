package com.acharzari.empresa.config;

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
        empresaService.mostrarCostesMensuales();
    }

}
