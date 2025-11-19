package com.umidov.springbootrestapicrud.restcontroller;

import com.umidov.springbootrestapicrud.enitity.Student;
import com.umidov.springbootrestapicrud.service.StudentServiceImp;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Student API", description = "CRUD operations for Student entity")
@RestController
@RequestMapping("/v1/student")
public class StudentRestController {

    private final StudentServiceImp studentServiceImp;

    @Autowired
    public StudentRestController(StudentServiceImp studentServiceImp) {
        this.studentServiceImp = studentServiceImp;
    }

    @Operation(summary = "Create a new student")
    @PostMapping("/save")
    public ResponseEntity<String> saveStudent(@RequestBody Student student) {
        Integer id = studentServiceImp.saveStudent(student);
        return new ResponseEntity<>("Student " + id + " saved", HttpStatus.OK);
    }

    @Operation(summary = "Update an existing student by ID")
    @PatchMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable("id") Integer id,
            @RequestBody Student student
    ) {
        Optional<Student> updatedStudent = studentServiceImp.updateStudent(id, student);
        return updatedStudent
                .map(s -> new ResponseEntity<>(s, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(summary = "Delete a student by ID")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable("id") Integer id) {
        studentServiceImp.deleteStudent(id);
        return new ResponseEntity<>("Student " + id + " deleted", HttpStatus.OK);
    }

    @Operation(summary = "Get a student by ID")
    @GetMapping("/getOneStudent/{id}")
    public ResponseEntity<Student> getOneStudent(@PathVariable("id") Integer id) {
        Student oneStudent = studentServiceImp.getOneStudent(id);
        return new ResponseEntity<>(oneStudent, HttpStatus.OK);
    }

    @Operation(summary = "Get all students")
    @GetMapping("/getAll")
    public List<Student> getAllStudents() {
        return studentServiceImp.getAllStudents();
    }
}
