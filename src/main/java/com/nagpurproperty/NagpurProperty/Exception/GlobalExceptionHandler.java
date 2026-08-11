package com.nagpurproperty.NagpurProperty.Exception;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class  GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleEntityNotFound(EntityNotFoundException ex) {
        ApiErrorResponse response = new ApiErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGenericException(Exception ex) {
        ApiErrorResponse response = new ApiErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Something went wrong: " + ex.getMessage()
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(AttendanceAlreadyMarkedException.class)
    public ResponseEntity<Map<String,Object>> handleAttendanceAlreadyMarkedException(AttendanceAlreadyMarkedException ex) {
    return buildResponse(HttpStatus.CONFLICT,ex.getMessage());
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<Map<String,Object>> handleUnauthorizedException(UnauthorizedException unauthorizedException){
        return buildResponse(HttpStatus.UNAUTHORIZED,unauthorizedException.getMessage());
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Map<String,Object>> handleBusinessException(BusinessException exception){
        return buildResponse(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleResourceNotFoundException(ResourceNotFoundException resourceNotFoundException){
        return buildResponse(HttpStatus.UNAUTHORIZED,resourceNotFoundException.getMessage());
    }
    @ExceptionHandler(HolidayException.class)
    public ResponseEntity<Map<String,Object>> handleHolidayException(HolidayException exception){
        return buildResponse(HttpStatus.BAD_REQUEST,exception.getMessage());
    }

    @ExceptionHandler(AssignmentAlreadyCompletedException.class)
    public ResponseEntity<Map<String,Object>> handleAssignmentAlreadyCompletedException(AssignmentAlreadyCompletedException exception){
        return buildResponse(HttpStatus.CONFLICT,exception.getMessage());
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<Map<String,Object>> handleInsufficientBalanceException(InsufficientBalanceException exception){
        return buildResponse(HttpStatus.BAD_REQUEST,exception.getMessage());
    }

    // Handles @Valid validation errors (RequestBody)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {

       /// Map<String, String> fieldErrors = new HashMap<>();
        // 1. Create a list to hold ALL error messages (no field names)
        List<String> errorMessages = new ArrayList<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                {
                    // Get the default message provided by the annotation (e.g., "Follow-up date is required.")
                    String errorMessage = error.getDefaultMessage();
                    errorMessages.add(errorMessage);
                }
        );

        //return ResponseEntity.badRequest().body(errors);
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("error", HttpStatus.BAD_REQUEST.getReasonPhrase());
        response.put("message", errorMessages);   // IMPORTANT → Add map inside "message"

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // Handles validation errors on @PathVariable, @RequestParam
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<?> handleConstraintViolationException(ConstraintViolationException ex) {

        Map<String, String> fieldErrors = new HashMap<>();

        ex.getConstraintViolations().forEach(violation ->
                fieldErrors.put(violation.getPropertyPath().toString(), violation.getMessage())
        );

       // return ResponseEntity.badRequest().body(errors);

        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("error", HttpStatus.BAD_REQUEST.getReasonPhrase());
        response.put("message", fieldErrors);   // IMPORTANT → Add map inside "message"

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(DuplicatedFcmTokenException.class)
    public ResponseEntity<Map<String,Object>> handleDuplicatedFcmTokenException(DuplicatedFcmTokenException duplicatedFcmTokenException){
        return buildResponse(HttpStatus.CONFLICT,duplicatedFcmTokenException.getMessage());
    }

    @ExceptionHandler(DuplicateRecordException.class)
    public ResponseEntity<Map<String,Object>> handleDuplicateRecordException(DuplicateRecordException exception){
        return buildResponse(HttpStatus.CONFLICT,exception.getMessage());
    }

    @ExceptionHandler(FollowUpExistsException.class)
    public ResponseEntity<Map<String,Object>> handleFollowUpExistsException(FollowUpExistsException exception){
        return buildResponse(HttpStatus.BAD_REQUEST,exception.getMessage());
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Map<String, Object>> handleBadCredentials(BadCredentialsException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", HttpStatus.UNAUTHORIZED.value());
        body.put("message", ex.getMessage());
        body.put("timestamp", LocalDateTime.now());
        return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return ResponseEntity.badRequest().body(error);
    }

    public ResponseEntity<Map<String,Object>> buildResponse(HttpStatus httpStatus, String message){
        Map<String,Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status",httpStatus.value());
        response.put("error",httpStatus.getReasonPhrase());
        response.put("message",message);
        return new ResponseEntity<>(response,httpStatus);
    }
}
