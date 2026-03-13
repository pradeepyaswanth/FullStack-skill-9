package com.klu.skilllab9.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.skilllab9.model.Student;
import com.klu.skilllab9.repository.StudentRepository;
import com.kluskilllab9.exception.StudentNotFoundException;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student getStudentById(int id) {

        Optional<Student> student = repository.findById(id);

        if(student.isPresent()) {
            return student.get();
        } else {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }
    }
}