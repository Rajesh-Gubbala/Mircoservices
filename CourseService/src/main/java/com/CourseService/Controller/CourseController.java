package com.CourseService.Controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.CourseService.Entity.Course;
import com.CourseService.Respository.CourseRepository;
import com.CourseService.Service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;
    
    @Autowired
    private CourseRepository courseRepository;

    @PostMapping
    public ResponseEntity<Course> createCourse(@RequestBody Course course) {
        return ResponseEntity.ok(courseService.createCourse(course));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        return ResponseEntity.ok(courseService.updateCourse(id, course));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.ok("Course deleted successfully!");
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id, 
                                           @RequestHeader("X-Request-Source") String courseIdHeader) {
        return switch (courseIdHeader.toLowerCase()) {
            case "1" -> (id == 1)
                ? FetchById(1)
                : ResponseEntity.badRequest().body("Given id not in the database " + id);
            case "2" -> (id == 2)
                ? FetchById(2)
                : ResponseEntity.badRequest().body("Given id not in the database " + id);
            case "3" -> (id == 3)
                ? FetchById(3)
                : ResponseEntity.badRequest().body("Given id not in the database " + id);
            default -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Getting Internal Server Error " + courseIdHeader);
        };
    }

	private ResponseEntity<Course> FetchById(long id) {
		return ResponseEntity.ok(courseService.getCourseById(id));
	}

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<Course>> getCoursesByName(@PathVariable String name) {
        return ResponseEntity.ok(courseService.getCoursesByName(name));
    }
    
    @GetMapping("/student/{studentId}")
    public List<Course> getCoursesByStudentId(@PathVariable Long studentId) {
        return courseRepository.findByStudentId(studentId);
    }

}

