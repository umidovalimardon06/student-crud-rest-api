package com.umidov.springbootrestapicrud.handler;

import com.umidov.springbootrestapicrud.errormodel.StudentError;
import com.umidov.springbootrestapicrud.exceptions.StudentNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Date;

@ControllerAdvice
public class CustomExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<StudentError> showError(
            StudentNotFoundException snf
    ){
        return new ResponseEntity<>(
                new StudentError(new Date().toString(),snf.getMessage()),
                HttpStatus.OK
        );
    }

}
