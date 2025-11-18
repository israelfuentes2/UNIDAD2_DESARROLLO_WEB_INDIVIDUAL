
package com.cea.hexagonal.adapter.database;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SpringDataComputadorRepository extends JpaRepository<ComputadorEntity, Long> {
    Optional<ComputadorEntity> findById(Long id);
}
