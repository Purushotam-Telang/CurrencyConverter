package com.currencyConverter.CurrencyConverter.Advice;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public String exceptionHandler(Exception e){
        return (e.getMessage());
    }
}
