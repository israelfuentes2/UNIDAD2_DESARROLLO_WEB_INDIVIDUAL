
package com.cea.hexagonal.service;

import com.cea.hexagonal.domain.Computador;
import com.cea.hexagonal.port.in.CrearComputadorUseCase;
import com.cea.hexagonal.port.in.ListarComputadoresUseCase;
import com.cea.hexagonal.port.out.ComputadorRepositoryPort;

import java.util.List;

/**
 * Servicio de aplicación que implementa los puertos de entrada del dominio.
 * Contiene la lógica de orquestación de casos de uso simples y delega almacenamiento
 * a los puertos de salida.
 */
public class ComputadorService implements CrearComputadorUseCase, ListarComputadoresUseCase {

    private final ComputadorRepositoryPort repository;

    public ComputadorService(ComputadorRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Computador crear(Computador computador) {
        // Aquí podrían añadirse reglas de negocio adicionales antes de persistir
        return repository.guardar(computador);
    }

    @Override
    public List<Computador> listar() {
        return repository.listar();
    }
}
