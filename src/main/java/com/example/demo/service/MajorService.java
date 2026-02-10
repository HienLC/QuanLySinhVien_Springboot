package com.example.demo.service;

import com.example.demo.entity.Major;
import java.util.List;

public interface MajorService {
    List<Major> getAllMajors();
    void saveMajor(Major major);
    Major getMajorById(Long id);
    void deleteMajor(Long id);
}