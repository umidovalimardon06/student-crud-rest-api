package com.umidov.springbootrestapicrud.errormodel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentError {
    private String date;
    private String message;
}
