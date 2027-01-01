
package com.admitflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.admitflow.entity.Institution;

public interface InstitutionRepository
        extends JpaRepository<Institution, Long> {

}

