package com.umidov.springbootrestapicrud.exceptions;

public class StudentNotFoundException extends RuntimeException{

    private static final long serialId = 1L;

    public StudentNotFoundException() {
        super();
    }
    public StudentNotFoundException(String msg) {
        super(msg);
    }
}
