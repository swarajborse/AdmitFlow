package com.admitflow.application;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationDocumentRepository extends JpaRepository<ApplicationDocument, Long> {
    List<ApplicationDocument> findAllByApplicationIdAndInstitutionId(Long applicationId, Long institutionId);
    Optional<ApplicationDocument> findByIdAndInstitutionId(Long id, Long institutionId);
}