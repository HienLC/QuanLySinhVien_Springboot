package com.example.demo.service;

import com.example.demo.entity.Major;
import com.example.demo.entity.Student;
import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();

    List<Major> getAllMajors();

    void save(Student s);

    Student getStudentById(Long id);

    void delete(Long id);
}