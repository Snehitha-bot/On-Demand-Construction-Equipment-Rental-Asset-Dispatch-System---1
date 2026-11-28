
package com.example.ContractorService;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ContractorRepository extends JpaRepository<ContractorEntity, Integer> {

    Optional<ContractorEntity> findByEmail(String email);

}
