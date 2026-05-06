package com.sheik.User_Management.Exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {
		
		ErrorResponse error = new ErrorResponse(
				              LocalDateTime.now(),
				              HttpStatus.NOT_FOUND.value(),
				              ex.getMessage()
				              );
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
	
	//invalid credentials/runtime exception
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntime(RuntimeException ex) {

        ErrorResponse error = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage()
        );

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }	
    
    
    //validate error
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex){
		
    	String message = ex.getBindingResult().getFieldError().getDefaultMessage();
    	
    	
    	ErrorResponse error =new ErrorResponse(
    			         LocalDateTime.now(),
    			         HttpStatus.BAD_REQUEST.value(),
    			         message);
    	
    	
    	return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    	
    }
    //access denied
    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ErrorResponse> handleAccessDenied(AuthorizationDeniedException ex){
		
    	ErrorResponse error = new ErrorResponse(
    			LocalDateTime.now(),
    			HttpStatus.FORBIDDEN.value(),
    			ex.getMessage());
    	
    	return new ResponseEntity<>(error,HttpStatus.FORBIDDEN);
    	
    }
    
    //fallback exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
    	
    	ErrorResponse error = new ErrorResponse(
    			LocalDateTime.now(),
    			HttpStatus.INTERNAL_SERVER_ERROR.value(),
    			ex.getMessage());
    	
    	return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
    	
    }
    
}
