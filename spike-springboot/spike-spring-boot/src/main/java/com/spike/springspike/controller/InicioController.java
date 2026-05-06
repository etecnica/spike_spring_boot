package com.spike.springspike.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador inicial de la aplicación Spike Investments.
 * Permite cargar la página principal del proyecto.
 */
@Controller
public class InicioController {

    /**
     * Método que muestra la página principal index.html.
     * @return nombre de la vista principal.
     */
    @GetMapping("/")
    public String mostrarInicio() {
        return "index";
    }
}