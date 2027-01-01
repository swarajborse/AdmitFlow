
package com.admitflow.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.admitflow.entity.Batch;

public interface BatchRepository extends JpaRepository<Batch, Long> {

    Optional<Batch> findByIdAndInstitutionId(Long id, Long institutionId);

    List<Batch> findAllByInstitutionId(Long institutionId);
}

