package com.UserService.Dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class StudentDTO {

	private Long id;

	private String firstName;

	private String lastName;

	private String email;

	private String password;

	private String phoneNumber;

}
