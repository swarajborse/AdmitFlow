
package com.admitflow.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.admitflow.entity.Staff;

public interface StaffRepository extends JpaRepository<Staff, Long> {

    Optional<Staff> findByIdAndInstitutionId(Long id, Long institutionId);

    List<Staff> findAllByInstitutionId(Long institutionId);
}

