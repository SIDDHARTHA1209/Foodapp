package com.commerse.online_food_order.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.commerse.online_food_order.dto.ResponseStructure;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	
	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<ResponseStructure<String>> NoSuchElementException(NoSuchElementException exception){
		ResponseStructure<String> response = new ResponseStructure<String>();
		response.setData(exception.getMessage());
		response.setMessage("Exception is created and handeled");
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		
		return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
	}
	
}
