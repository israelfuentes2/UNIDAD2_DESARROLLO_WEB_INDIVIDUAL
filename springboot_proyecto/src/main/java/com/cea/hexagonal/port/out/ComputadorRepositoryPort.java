
package com.cea.hexagonal.port.out;

import com.cea.hexagonal.domain.Computador;
import java.util.*;

public interface ComputadorRepositoryPort {
    Computador guardar(Computador computador);
    List<Computador> listar();
    Optional<Computador> buscarPorId(Long id);
}
