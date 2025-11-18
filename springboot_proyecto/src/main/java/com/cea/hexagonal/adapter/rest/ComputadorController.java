
package com.cea.hexagonal.adapter.rest;

import com.cea.hexagonal.domain.Computador;
import com.cea.hexagonal.port.in.CrearComputadorUseCase;
import com.cea.hexagonal.port.in.ListarComputadoresUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador REST que actúa como adaptador de entrada. Expone endpoints HTTP
 * y mapea entre DTOs y el dominio.
 */
@RestController
@RequestMapping("/api/v1/computadores")
public class ComputadorController {

    private final CrearComputadorUseCase crearUseCase;
    private final ListarComputadoresUseCase listarUseCase;

    public ComputadorController(CrearComputadorUseCase crearUseCase, ListarComputadoresUseCase listarUseCase) {
        this.crearUseCase = crearUseCase;
        this.listarUseCase = listarUseCase;
    }

    @PostMapping
    public ResponseEntity<ComputadorResponse> crear(@RequestBody ComputadorRequest request) {
        Computador creado = crearUseCase.crear(request.toDomain());
        return ResponseEntity.ok(ComputadorResponse.fromDomain(creado));
    }

    @GetMapping
    public ResponseEntity<List<ComputadorResponse>> listar() {
        List<ComputadorResponse> lista = listarUseCase.listar()
                .stream()
                .map(ComputadorResponse::fromDomain)
                .collect(Collectors.toList());
        return ResponseEntity.ok(lista);
    }
}
