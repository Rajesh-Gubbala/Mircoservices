package com.UserService.Dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentWithCourseDTO {
	
	private Long id;
	
	private String firstName;

	private String lastName;

	private String email;

	private String password;

	private String phoneNumber;
	
	private List<CourseDTO> course;
	
	

}
