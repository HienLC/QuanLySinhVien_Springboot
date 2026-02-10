package com.example.demo.service;

import com.example.demo.entity.AcademicYear;
import com.example.demo.repository.AcademicYearRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AcademicYearService {

    @Autowired
    private AcademicYearRepository academicYearRepository;

    public List<AcademicYear> getAll() {
        return academicYearRepository.findAll();
    }

    public AcademicYear getById(Long id) {
        return academicYearRepository.findById(id).orElse(null);
    }

    public void save(AcademicYear academicYear) {
        academicYearRepository.save(academicYear);
    }

    public void delete(Long id) {
        academicYearRepository.deleteById(id);
    }
}