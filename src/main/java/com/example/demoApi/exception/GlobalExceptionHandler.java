package com.example.demoApi.exception;

import com.example.demoApi.dto.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> exceptionHandler(
            Exception e,
            WebRequest request

    ){
        ErrorDto dto = new ErrorDto(e.getMessage(),new Date(), request.getDescription(false));
        return new  ResponseEntity<>(dto,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDto> ResourceNotFoundExceptionHandler(
            ResourceNotFoundException e,
            WebRequest request
    ){

        ErrorDto dto = new ErrorDto(e.getMessage(),new Date(), request.getDescription(false));
        return new  ResponseEntity<>(dto,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
