package com.UserService.Service.ServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestTemplate;

import com.UserService.Config.CourseClient;
import com.UserService.Dto.CourseDTO;
import com.UserService.Dto.StudentWithCourseDTO;
import com.UserService.Entity.Student;
import com.UserService.Repository.StudentRepository;
import com.UserService.Service.StudentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepository;

//	  @Autowired
//	  private RestTemplate restTemplate;

	@Autowired
	private CourseClient courseClient;

	@Override
	public Student createStudent(Student student) {
		return studentRepository.save(student);
	}

	@Override
	public Student updateStudent(Long id, Student student) {
		Optional<Student> optional = studentRepository.findById(id);
		if (optional.isPresent()) {
			Student existing = optional.get();
			existing.setFirstName(student.getFirstName());
			existing.setLastName(student.getLastName());
			existing.setEmail(student.getEmail());
			existing.setPassword(student.getPassword());
			existing.setPhoneNumber(student.getPhoneNumber());
			return studentRepository.save(existing);
		} else {
			throw new RuntimeException("Student not found with id: " + id);
		}
	}

	@Override
	public void deleteStudent(Long id) {
		studentRepository.deleteById(id);
	}

	@Override
	public Student getStudentById(Long id) {
		return studentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
	}

	@Override
	public List<Student> getStudentByName(String name) {
		return studentRepository.findByFirstName(name);
	}

	@Override
	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}

//    public StudentWithCourseDTO getStudentWithCourses(Long studentId) {
//        Student student = studentRepository.findById(studentId)
//            .orElseThrow(() -> new RuntimeException("Student not found"));
//
//        // REST call to Course Microservice
//        String courseServiceUrl = "http://localhost:9091/courses/student/" + studentId;
//
//        ResponseEntity<CourseDTO[]> response =
//            restTemplate.getForEntity(courseServiceUrl, CourseDTO[].class);
//
//        List<CourseDTO> courses = Arrays.asList(response.getBody());
//
//        // Combine both into one DTO
//        StudentWithCourseDTO dto = new StudentWithCourseDTO();
//        dto.setId(student.getId());
//        dto.setFirstName(student.getFirstName());
//        dto.setLastName(student.getLastName());
//        dto.setEmail(student.getEmail());
//        dto.setPassword(student.getPassword());
//        dto.setPhoneNumber(student.getPhoneNumber());
//        dto.setCourse(courses);
//
//        return dto;
//    }

	/////////////////////////////////////////////////////

	@Override
	public CourseDTO CreateCourse(CourseDTO course) {
		// TODO Auto-generated method stub
		return courseClient.CreateCourse(course);
	}

	@Override
	public CourseDTO UpdateCourse(Long id, CourseDTO course) {
		// TODO Auto-generated method stub
		return courseClient.UpdateCourse(id, course);
	}

	@Override
	public String DeleteCourse(Long id) {
		// TODO Auto-generated method stub
		return courseClient.DeleteCourse(id);
	}

	@Override
	public CourseDTO GetCourseById(Long id,String SystemSource) {
		// TODO Auto-generated method stub
		return courseClient.GetCourseById(id,SystemSource);
	}

}
