
package com.admitflow.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.admitflow.entity.Course;
import com.admitflow.service.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getAllCourses(
            @RequestHeader("X-Institution-Id") Long institutionId) {

        return courseService.getAllCourses(institutionId);
    }

    @GetMapping("/{courseId}")
    public Course getCourse(
            @PathVariable("courseId") Long courseId,
            @RequestHeader("X-Institution-Id") Long institutionId) {

        return courseService.getCourse(courseId, institutionId);
    }
}

