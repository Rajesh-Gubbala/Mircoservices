package com.UserService.ExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import feign.FeignException;

@RestControllerAdvice
public class ExceptionHandler {
	
//	@org.springframework.web.bind.annotation.ExceptionHandler(FeignException.BadRequest.class)
//	public ResponseEntity<String> HandleBadRequests(FeignException.BadRequest ex){
//		return ResponseEntity.badRequest().body(ex.contentUTF8());
//	}
//	
//	@org.springframework.web.bind.annotation.ExceptionHandler(FeignException.InternalServerError.class)
//	public ResponseEntity<String> HandleServerError(FeignException.InternalServerError ex){
//		return ResponseEntity.internalServerError().body(ex.contentUTF8());
//	}
//	
//	@org.springframework.web.bind.annotation.ExceptionHandler(Exception.class)
//	public ResponseEntity<String> HandleException(Exception ex){
//		return ResponseEntity.badRequest().body(ex.getMessage());
//	}
	
	@org.springframework.web.bind.annotation.ExceptionHandler(FeignException.class)
	public ResponseEntity<String> HandleFeignException(FeignException ex){
		int status=ex.status();
		String message=ex.contentUTF8();
		
		return switch(status) {
		case 400->ResponseEntity.badRequest().body("You are Getting 400 Error Ra Babu");
		case 500->ResponseEntity.internalServerError().body(message);
		case 503->ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(message);
		default ->ResponseEntity.status(status).body("Unexcepted Error");
		
		};
	}

}
