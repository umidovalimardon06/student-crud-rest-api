package com.umidov.springbootrestapicrud.repository;

import com.umidov.springbootrestapicrud.enitity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {
}
