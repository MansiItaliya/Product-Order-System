package com.example.GlobalException;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.example.ApiError.ApiError;
import com.example.ApiError.SubError;

import jakarta.servlet.http.HttpServletRequest;

@Order(Ordered.HIGHEST_PRECEDENCE)
@ControllerAdvice
public class HandleGlobalException {
	
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<ApiError> handleNotFoundException(NotFoundException ex,HttpServletRequest request){
		ApiError apiError=new ApiError(HttpStatus.NOT_FOUND.value(),"RESOURCE_NOT_FOUND",ex.getError(),request.getRequestURI());
		return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(UserAuthenticationException.class)
	public ResponseEntity<ApiError> handleUserAuthenticationException(UserAuthenticationException ex,HttpServletRequest request){
		ApiError apiError=new ApiError(HttpStatus.FORBIDDEN.value(),"FORBIDDEN",ex.getError(),request.getRequestURI());
		return new ResponseEntity<>(apiError,HttpStatus.FORBIDDEN);
	}
	
	@ExceptionHandler(UserException.class)
	public ResponseEntity<ApiError> handleUserException(UserException ex,HttpServletRequest request){
		ApiError apiError=new ApiError(HttpStatus.CONFLICT.value(),"CONFLICT",ex.getError(),request.getRequestURI());
		return new ResponseEntity<>(apiError,HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleUserAuthenticationException(MethodArgumentNotValidException ex,HttpServletRequest request){
		
		List<SubError> subErrors = ex.getBindingResult()
				.getFieldErrors()
				.stream()
				.map(e-> new SubError(e.getObjectName(),e.getField(),e.getRejectedValue(),e.getDefaultMessage()))
				.toList();
		
		ApiError apiError=new ApiError(HttpStatus.BAD_REQUEST.value(),ex.getMessage(),"BAD_REQUEST",request.getRequestURI(),subErrors);
		return new ResponseEntity<>(apiError,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<Object> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex,HttpServletRequest request) {	
		
		String error=String.format("The parameter '%s' of value '%s' cound not converted into '%s",
				ex.getName(),ex.getValue(),ex.getRequiredType().getSimpleName());
		ApiError apiError=new ApiError(HttpStatus.BAD_REQUEST.value(),error,ex.getMessage(),request.getRequestURI());
		
		return new ResponseEntity<>(apiError,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Object> handleException(Exception ex,HttpServletRequest request){
		ApiError apiError=new ApiError(HttpStatus.INTERNAL_SERVER_ERROR.value(),"INTERNAL_SERVER_ERROR",ex.getMessage(),request.getRequestURI());
		return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
	}	
	
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiError> handleUserAuthenticationException(HttpMessageNotReadableException ex,HttpServletRequest request){
		ApiError apiError=new ApiError(HttpStatus.BAD_REQUEST.value(),"MALFORMED JSON request",ex.getMessage(),request.getRequestURI());
		return new ResponseEntity<>(apiError,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(HttpMessageNotWritableException.class)
	public ResponseEntity<ApiError> handleUserAuthenticationException(HttpMessageNotWritableException ex,HttpServletRequest request){
		ApiError apiError=new ApiError(HttpStatus.INTERNAL_SERVER_ERROR.value(),"Error Writing JSON Request",ex.getMessage(),request.getRequestURI());
		return new ResponseEntity<>(apiError,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
