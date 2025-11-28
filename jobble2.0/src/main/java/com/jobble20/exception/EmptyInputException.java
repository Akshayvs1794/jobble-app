package com.jobble20.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
@Component
public class EmptyInputException extends RuntimeException
{
    private static final long serialVersionUID = 1L;
    private String errorCode;
    private String errorMessage;

    public EmptyInputException(String message) {
        super(message);
    }
}
