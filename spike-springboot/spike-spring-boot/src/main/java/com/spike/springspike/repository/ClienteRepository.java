package com.spike.springspike.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spike.springspike.model.Cliente;

/**
 * Repositorio encargado de gestionar las operaciones CRUD
 * de la entidad Cliente en la base de datos.
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}