package com.UserService.Service;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.UserService.Dto.CourseDTO;
import com.UserService.Dto.StudentWithCourseDTO;
import com.UserService.Entity.Student;

public interface StudentService {
	Student createStudent(Student student);

	Student updateStudent(Long id, Student student);

	void deleteStudent(Long id);

	Student getStudentById(Long id);

	List<Student> getStudentByName(String name);

	List<Student> getAllStudents();
	
//	StudentWithCourseDTO getStudentWithCourses(Long id);
	
	/////////////////////////////////////////
    CourseDTO CreateCourse(@RequestBody CourseDTO course);

    CourseDTO UpdateCourse(@PathVariable Long id, @RequestBody CourseDTO course);

    String DeleteCourse(@PathVariable Long id);
    
    CourseDTO GetCourseById(@PathVariable Long id,String courseIdHeader);

}
