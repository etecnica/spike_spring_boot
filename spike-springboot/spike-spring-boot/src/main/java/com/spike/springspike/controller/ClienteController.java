package com.spike.springspike.controller;

import com.spike.springspike.model.Cliente;
import com.spike.springspike.repository.ClienteRepository;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Controlador encargado de gestionar las rutas del módulo Cliente.
 * Permite listar clientes y registrar nuevos clientes desde la interfaz web.
 */
@Controller
public class ClienteController {

    private final ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    /**
     * Muestra el formulario y el listado de clientes registrados.
     * @param model objeto que permite enviar datos a la vista.
     * @return vista clientes.html.
     */
    @GetMapping("/clientes")
    public String listarClientes(Model model) {
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("clientes", clienteRepository.findAll());
        return "clientes";
    }

    /**
     * Guarda un nuevo cliente en la base de datos.
     * @param cliente datos del cliente recibidos desde el formulario.
     * @param result resultado de las validaciones.
     * @param model objeto para retornar datos a la vista.
     * @return redirección o vista clientes.html si hay errores.
     */
    @PostMapping("/clientes/guardar")
    public String guardarCliente(@Valid Cliente cliente, BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("clientes", clienteRepository.findAll());
            return "clientes";
        }

        if (cliente.getRol() == null || cliente.getRol().isBlank()) {
            cliente.setRol("cliente");
        }

        clienteRepository.save(cliente);
        return "redirect:/clientes";
    }
}