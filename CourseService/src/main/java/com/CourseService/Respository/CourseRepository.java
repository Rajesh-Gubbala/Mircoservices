package com.CourseService.Respository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.CourseService.Entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByCourseName(String courseName);

	List<Course> findByStudentId(Long studentId);
}

