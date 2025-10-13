package com.empresa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Esta anotación mágica activa la autoconfiguración, el escaneo de componentes, etc.
@SpringBootApplication
public class MiProyectoBackendApplication {

    // El método main, el punto de entrada estándar de cualquier aplicación Java
    public static void main(String[] args) {
        SpringApplication.run(MiProyectoBackendApplication.class, args);
    }
}