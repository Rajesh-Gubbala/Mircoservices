package com.CourseService.Service;


import java.util.List;
import com.CourseService.Entity.Course;

public interface CourseService {
    Course createCourse(Course course);
    Course updateCourse(Long id, Course course);
    void deleteCourse(Long id);
    Course getCourseById(Long id);
    List<Course> getAllCourses();
    List<Course> getCoursesByName(String name);
}

