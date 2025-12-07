package com.comcubs.capStoneProject.exception;

import com.comcubs.capStoneProject.dto.ErrorDetail;
import com.comcubs.capStoneProject.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleEmployeeNotFoundException(EmployeeNotFoundException ex) {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .code("ESMS_CM_40001")
                .reason("EMPLOYEE_NOT_FOUND")
                .status(HttpStatus.NOT_FOUND.value() + " " + HttpStatus.NOT_FOUND.getReasonPhrase())
                .timestamp(Instant.now())
                .message(ex.getMessage())
                .errors(List.of(ErrorDetail.builder()
                        .effectedValue("employeeId")
                        .detail(ex.getMessage())
                        .exception("EmployeeNotFoundException")
                        .build()))
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DepartmentValidationException.class)
    public ResponseEntity<ErrorResponse> handleDepartmentValidationException(DepartmentValidationException ex) {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .code("ESMS_CM_40012")
                .reason("INVALID_DEPARTMENT")
                .status(HttpStatus.BAD_REQUEST.value() + " " + HttpStatus.BAD_REQUEST.getReasonPhrase())
                .timestamp(Instant.now())
                .message(ex.getMessage())
                .errors(List.of(ErrorDetail.builder()
                        .effectedValue("department")
                        .detail("Allowed departments: IT, HR, Finance, Admin")
                        .exception("DepartmentValidationException")
                        .build()))
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        List<ErrorDetail> errorDetails = new ArrayList<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errorDetails.add(ErrorDetail.builder()
                    .effectedValue(fieldName)
                    .detail(errorMessage)
                    .exception("ValidationException")
                    .build());
        });

        ErrorResponse errorResponse = ErrorResponse.builder()
                .code("ESMS_CM_40000")
                .reason("VALIDATION_ERROR")
                .status(HttpStatus.BAD_REQUEST.value() + " " + HttpStatus.BAD_REQUEST.getReasonPhrase())
                .timestamp(Instant.now())
                .message("Validation failed for the request")
                .errors(errorDetails)
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .code("ESMS_CM_50000")
                .reason("INTERNAL_SERVER_ERROR")
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value() + " "
                        + HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .timestamp(Instant.now())
                .message(ex.getMessage())
                .errors(List.of(ErrorDetail.builder()
                        .effectedValue("general")
                        .detail(ex.getMessage())
                        .exception(ex.getClass().getSimpleName())
                        .build()))
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
