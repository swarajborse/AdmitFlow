
package com.admitflow.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.admitflow.entity.Course;
import com.admitflow.repository.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course getCourse(Long courseId, Long institutionId) {

        return courseRepository
                .findByIdAndInstitutionId(courseId, institutionId)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Course not found"
                    ));
    }

    public List<Course> getAllCourses(Long institutionId) {
        return courseRepository.findAllByInstitutionId(institutionId);
    }
}

