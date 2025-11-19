package com.umidov.springbootrestapicrud.service;

import com.umidov.springbootrestapicrud.enitity.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {
    Integer saveStudent(Student student);
    Optional<Student> updateStudent(Integer id, Student student);
    void deleteStudent(Integer id);
    Student getOneStudent(Integer id);
    List<Student> getAllStudents();
}
