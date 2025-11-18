
package com.cea.hexagonal.port.in;

import com.cea.hexagonal.domain.Computador;

public interface CrearComputadorUseCase {
    com.cea.hexagonal.domain.Computador crear(Computador computador);
}
