package com.ram.orm.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InstructorNotFoundException.class)
    public ResponseEntity<String> handleInstructorNotFoundException(InstructorNotFoundException ex){
        Logger logger=LoggerFactory.getLogger("ExceptionLogger");

        logger.info(ex.getMessage());
        
        return ResponseEntity.ok().body(ex.getMessage());

    }
    
}
