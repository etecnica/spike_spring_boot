package com.spike.springspike.controller;

import com.spike.springspike.model.Cliente;
import com.spike.springspike.repository.ClienteRepository;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Controlador encargado de gestionar las rutas del módulo Cliente.
 * Permite registrar, listar, editar, actualizar y eliminar clientes.
 */
@Controller
public class ClienteController {

    private final ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    /**
     * Muestra el formulario de registro y el listado de clientes.
     */
    @GetMapping("/clientes")
    public String listarClientes(Model model) {
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("clientes", clienteRepository.findAll());
        return "clientes";
    }

    /**
     * Guarda un nuevo cliente en la base de datos.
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

    /**
     * Muestra el formulario de edición de un cliente existente.
     */
    @GetMapping("/clientes/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {

        Cliente cliente = clienteRepository.findById(id).orElse(null);

        if (cliente == null) {
            return "redirect:/clientes";
        }

        model.addAttribute("cliente", cliente);
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("modoEdicion", true);

        return "clientes";
    }

    /**
     * Actualiza la información de un cliente existente.
     */
    @PostMapping("/clientes/actualizar/{id}")
    public String actualizarCliente(@PathVariable Integer id, @Valid Cliente cliente, BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("clientes", clienteRepository.findAll());
            model.addAttribute("modoEdicion", true);
            return "clientes";
        }

        cliente.setId(id);

        if (cliente.getRol() == null || cliente.getRol().isBlank()) {
            cliente.setRol("cliente");
        }

        clienteRepository.save(cliente);
        return "redirect:/clientes";
    }

    /**
     * Elimina un cliente de la base de datos según su id.
     */
    @GetMapping("/clientes/eliminar/{id}")
    public String eliminarCliente(@PathVariable Integer id) {
        clienteRepository.deleteById(id);
        return "redirect:/clientes";
    }
}