package com.UserService.Config;

import java.net.http.HttpClient.Builder;
import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.reactive.function.client.WebClient;
import com.UserService.Dto.CourseDTO;

@FeignClient(name="course-client",url = "${application.services.course.url}")
public interface CourseClient {
	
	
	
	    @PostMapping
	    CourseDTO CreateCourse(@RequestBody CourseDTO course);

	    @PutMapping("/{id}")
	    CourseDTO UpdateCourse(@PathVariable Long id, @RequestBody CourseDTO course);

	    @DeleteMapping("/{id}")
	    String DeleteCourse(@PathVariable Long id);

	    @GetMapping("/{id}")
	    CourseDTO GetCourseById(@PathVariable Long id,@RequestHeader("X-Request-Source")String courseIdHeader);

	    @GetMapping
	    List<CourseDTO> GetAllCourses();

	    @GetMapping("/name/{name}")
	    List<CourseDTO> getCoursesByName(@PathVariable String name);
	    
	    @GetMapping("/student/{studentId}")
	    List<CourseDTO> getCoursesByStudentId(@PathVariable Long studentId);
	
	
	
//	@Bean
//	public WebClient getwebClient(WebClient.Builder builder) {
//		return builder.build();
//	}
	
	
	

}
