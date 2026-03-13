package com.klu.skilllab9.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.skilllab9.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}