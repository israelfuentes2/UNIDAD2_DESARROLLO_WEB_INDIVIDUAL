
package com.cea.hexagonal.adapter.database;

import com.cea.hexagonal.domain.Computador;
import com.cea.hexagonal.port.out.ComputadorRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementación del puerto de salida ComputadorRepositoryPort usando JPA.
 * Este adaptador traduce entre la entidad JPA (infrasestructura) y el dominio.
 */
@Repository
public class ComputadorRepositoryAdapter implements ComputadorRepositoryPort {

    private final SpringDataComputadorRepository jpa;

    public ComputadorRepositoryAdapter(SpringDataComputadorRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Computador guardar(Computador computador) {
        ComputadorEntity e = toEntity(computador);
        ComputadorEntity saved = jpa.save(e);
        return toDomain(saved);
    }

    @Override
    public List<Computador> listar() {
        return jpa.findAll().stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public Optional<Computador> buscarPorId(Long id) {
        return jpa.findById(id).map(this::toDomain);
    }

    private Computador toDomain(ComputadorEntity e) {
        return new Computador(
                e.getId(),
                e.getMarca(),
                e.getCategoria(),
                e.getMarcaCpu(),
                e.getVelocidadCpuGhz(),
                e.getTecnologiaRam(),
                e.getCapacidadRamGb(),
                e.getTecnologiaDisco(),
                e.getCapacidadDiscoGb(),
                e.getNumPuertosUsb(),
                e.getNumPuertosHdmi(),
                e.getMarcaMonitor(),
                e.getPulgadasMonitor(),
                e.getPrecio()
        );
    }

    private ComputadorEntity toEntity(Computador c) {
        ComputadorEntity e = new ComputadorEntity();
        e.setId(c.getId());
        e.setMarca(c.getMarca());
        e.setCategoria(c.getCategoria());
        e.setMarcaCpu(c.getMarcaCpu());
        e.setVelocidadCpuGhz(c.getVelocidadCpuGhz());
        e.setTecnologiaRam(c.getTecnologiaRam());
        e.setCapacidadRamGb(c.getCapacidadRamGb());
        e.setTecnologiaDisco(c.getTecnologiaDisco());
        e.setCapacidadDiscoGb(c.getCapacidadDiscoGb());
        e.setNumPuertosUsb(c.getNumPuertosUsb());
        e.setNumPuertosHdmi(c.getNumPuertosHdmi());
        e.setMarcaMonitor(c.getMarcaMonitor());
        e.setPulgadasMonitor(c.getPulgadasMonitor());
        e.setPrecio(c.getPrecio());
        return e;
    }
}
