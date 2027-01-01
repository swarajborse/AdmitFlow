
package com.admitflow.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.admitflow.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

    // Find a course only if it belongs to the given institution
    Optional<Course> findByIdAndInstitutionId(Long id, Long institutionId);

    // Get all courses belonging to a particular institution
    List<Course> findAllByInstitutionId(Long institutionId);
}

