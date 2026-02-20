package com.UserService.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.UserService.Dto.CourseDTO;
import com.UserService.Dto.StudentWithCourseDTO;
import com.UserService.Entity.Student;
import com.UserService.Service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	@Autowired
    private StudentService studentService;

//    @PostMapping("/new")
//    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
//        return ResponseEntity.ok(studentService.createStudent(student));
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
//        return ResponseEntity.ok(studentService.updateStudent(id, student));
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
//        studentService.deleteStudent(id);
//        return ResponseEntity.ok("Student deleted successfully!");
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
//        return ResponseEntity.ok(studentService.getStudentById(id));
//    }
//
//    @GetMapping("/name/{name}")
//    public ResponseEntity<List<Student>> getStudentByName(@PathVariable String name) {
//        return ResponseEntity.ok(studentService.getStudentByName(name));
//    }
//
//    @GetMapping
//    public ResponseEntity<List<Student>> getAllStudents() {
//        return ResponseEntity.ok(studentService.getAllStudents());
//    }
    
//    @GetMapping("/studentWithCourses/{id}")
//    public ResponseEntity<StudentWithCourseDTO> getStudentWithCourses(@PathVariable Long id) {
//        return ResponseEntity.ok(studentService.getStudentWithCourses(id));
//    }
    
    @PostMapping
    public CourseDTO CreateCourseDetails(@RequestBody CourseDTO course) {
    	return studentService.CreateCourse(course);
    }

    @PutMapping("/{id}")
    public CourseDTO UpdateCourseDetails(@PathVariable Long id, @RequestBody CourseDTO course) {
    	return studentService.UpdateCourse(id, course);
    }

    @DeleteMapping("/{id}")
    public String DeleteCourseId(@PathVariable Long id) {
    	return studentService.DeleteCourse(id);
    }

    @GetMapping("/{id}")
    public CourseDTO GetCourseByIdDetails(@PathVariable Long id,@RequestParam("courseIdHeader")String courseIdHeader) {
    	return studentService.GetCourseById(id,courseIdHeader);
    }


}
