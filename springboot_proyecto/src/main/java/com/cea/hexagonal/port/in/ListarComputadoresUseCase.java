
package com.cea.hexagonal.port.in;

import com.cea.hexagonal.domain.Computador;
import java.util.List;

public interface ListarComputadoresUseCase {
    List<Computador> listar();
}
