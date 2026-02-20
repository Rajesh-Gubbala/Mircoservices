package com.CourseService.Service.ServiceImpl;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CourseService.Entity.Course;
import com.CourseService.Respository.CourseRepository;
import com.CourseService.Service.CourseService;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        Optional<Course> optional = courseRepository.findById(id);
        if (optional.isPresent()) {
            Course existing = optional.get();
            existing.setCourseName(course.getCourseName());
            existing.setDescription(course.getDescription());
            existing.setPrice(course.getPrice());
            existing.setStudentId(course.getStudentId());
            return courseRepository.save(existing);
        } else {
            throw new RuntimeException("Course not found with id: " + id);
        }
    }

    @Override
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public List<Course> getCoursesByName(String name) {
        return courseRepository.findByCourseName(name);
    }
}

