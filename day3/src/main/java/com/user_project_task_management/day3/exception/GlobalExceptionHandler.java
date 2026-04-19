package com.user_project_task_management.day3.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@ControllerAdvice
//@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNameExistsException.class)
    public ResponseEntity<ApiError>userNameExistsException(UserNameExistsException pe,HttpServletRequest request)
    {
        ApiError apiError = new ApiError();
        apiError.setResponseStatusCode(HttpStatus.BAD_REQUEST.value());
        apiError.setResponseErrorMessage(pe.getMessage());
        apiError.setApiURI(request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }

    @ExceptionHandler(UserPasswordExistsException.class)
    public ResponseEntity<ApiError>userPasswordException(UserPasswordExistsException pe,HttpServletRequest request)
    {
        ApiError apiError = new ApiError();
        apiError.setResponseStatusCode(HttpStatus.BAD_REQUEST.value());
        apiError.setResponseErrorMessage(pe.getMessage());
        apiError.setApiURI(request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError>methodArgumentInvalidException(MethodArgumentNotValidException me, HttpServletRequest r)
    {
        String errors = me.getBindingResult().getFieldErrors().stream()
                .map(error-> error.getField()+" : "+error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        ApiError apiError = new ApiError();
        apiError.setResponseStatusCode(HttpStatus.BAD_REQUEST.value());
        apiError.setResponseErrorMessage(errors);
        apiError.setApiURI(r.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(apiError);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiError>dataIntegrityViolationException(DataIntegrityViolationException de,HttpServletRequest request)
    {
        ApiError apiError = new ApiError();
        apiError.setResponseStatusCode(HttpStatus.BAD_REQUEST.value());
        apiError.setResponseErrorMessage(de.getMessage());
        apiError.setApiURI(request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(apiError);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiError>constraintViolationException(ConstraintViolationException pe,HttpServletRequest request)
    {
        String errors = pe.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .collect(Collectors.joining(", "));

        ApiError apiError = new ApiError();
        apiError.setResponseStatusCode(HttpStatus.BAD_REQUEST.value());
        apiError.setResponseErrorMessage(pe.getMessage());
        apiError.setApiURI(request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }
    @ExceptionHandler(UserEmailExistsException.class)
 public ResponseEntity<ApiError>userEmailExistsException(UserEmailExistsException pe, HttpServletRequest request)
    {

        ApiError apiError = new ApiError();
        apiError.setResponseStatusCode(HttpStatus.BAD_REQUEST.value());
        apiError.setResponseErrorMessage(pe.getMessage());
        apiError.setApiURI(request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiError>userNotFoundException(UserNotFoundException pe,HttpServletRequest request)
    {
        ApiError apiError = new ApiError();
        apiError.setResponseStatusCode(HttpStatus.NOT_FOUND.value());
        apiError.setResponseErrorMessage(pe.getMessage());
        apiError.setApiURI(request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);
    }

    @ExceptionHandler(ProjectNotFoundException.class)
    public ResponseEntity<ApiError>projectNotFoundException(ProjectNotFoundException pe,HttpServletRequest request)
    {
        ApiError apiError = new ApiError();
        apiError.setResponseStatusCode(HttpStatus.NOT_FOUND.value());
        apiError.setResponseErrorMessage(pe.getMessage());
        apiError.setApiURI(request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);
    }
}
