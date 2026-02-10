package com.example.demo.service.impl;

import com.example.demo.entity.Major;
import com.example.demo.entity.Student;
import com.example.demo.repository.MajorRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepository sRepo;
    @Autowired
    private MajorRepository mRepo;

    @Override
    public List<Student> getAllStudents() {
        return sRepo.findAll();
    }

    @Override
    public List<Major> getAllMajors() {
        return mRepo.findAll();
    }

    @Override
    public void save(Student s) {
        sRepo.save(s);
    }

    @Override
    public Student getStudentById(Long id) {
        return sRepo.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        sRepo.deleteById(id);
    }
}