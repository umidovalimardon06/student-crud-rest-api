package com.umidov.springbootrestapicrud.service;

import com.umidov.springbootrestapicrud.enitity.Student;
import com.umidov.springbootrestapicrud.exceptions.StudentNotFoundException;
import com.umidov.springbootrestapicrud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImp implements StudentService {

    @Autowired
    public StudentRepository studentRepository;

    @Autowired
    public StudentServiceImp(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    @Override
    public Integer saveStudent(Student student) {
        student = studentRepository.save(student);
        return student.getId();
    }

    @Override
    public Optional<Student> updateStudent(Integer id, Student student) {
        Optional<Student> wrappedStudent = studentRepository.findById(id);
        if (!studentRepository.existsById(id) ||
                !wrappedStudent.equals(studentRepository.findById(id))) {
            throw new StudentNotFoundException("Student " + student.getId() + " is not exist!");
        }

        studentRepository.save(student);
        return studentRepository.findById(id);
    }

    @Override
    public void deleteStudent(Integer id) {
        if (!studentRepository.existsById(id)){
            throw new StudentNotFoundException("Student " + id + " is not exist!");
        }
        studentRepository.deleteById(id);
    }

    @Override
    public Student getOneStudent(Integer id) {
        if (!studentRepository.existsById(id)){
            throw new StudentNotFoundException("Student " + id + " is not exist!");
        }
        return studentRepository.findById(id).orElseThrow(
                () -> new StudentNotFoundException("Student " + id + " not found")
        );
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
