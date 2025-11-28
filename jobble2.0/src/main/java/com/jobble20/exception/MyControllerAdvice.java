package com.jobble20.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;
import java.util.NoSuchElementException;

@ControllerAdvice
public class MyControllerAdvice extends ResponseEntityExceptionHandler
{
    @ExceptionHandler(EmptyInputException.class)
    public ResponseEntity<ApiError> handleEmptyInput(EmptyInputException emptyInputException)
    {
        String msg = "Input field is Empty, Please look into it ..";
        ApiError error = new ApiError(400, msg, new Date());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NoSuchFieldException.class)
    public ResponseEntity<ApiError> handleNoSuchField(NoSuchFieldException noSuchFieldException)
    {
        String msg = "No value is present in DB, Please change your request ..";
        ApiError error = new ApiError(400, msg, new Date());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ApiError> handleNoSuchField(NoSuchElementException noSuchElementException)
    {
        String msg = "No value is present in DB, Please change your request ..";
        ApiError error = new ApiError(400, msg, new Date());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> IllegalArgumentField(IllegalArgumentException illegalArgumentException)
    {
        String msg = "No Job Posts found in DB,Please add valid argument ..";
        return new ResponseEntity<>(msg, HttpStatus.NOT_FOUND);
    }

    @Override
    protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request)
    {
        String msg = "Please change your HTTP method type ..";
        ApiError error = new ApiError(405, msg, new Date());

        return new ResponseEntity<>(error, HttpStatus.METHOD_NOT_ALLOWED);
    }
}
