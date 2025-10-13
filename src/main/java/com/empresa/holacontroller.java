package com.empresa;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class holacontroller {

    // Esto crea un "plato" en el menú en la ruta "/hola"
    @GetMapping("/hola")
    public String miPrimerEndpoint() {
        return "¡Mi backend está funcionando!";
    }
}