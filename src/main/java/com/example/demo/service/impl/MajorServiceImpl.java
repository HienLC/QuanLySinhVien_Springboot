package com.example.demo.service.impl;

import com.example.demo.entity.Major;
import com.example.demo.repository.MajorRepository;
import com.example.demo.service.MajorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MajorServiceImpl implements MajorService {
    @Autowired
    private MajorRepository majorRepository;

    @Override
    public List<Major> getAllMajors() {
        return majorRepository.findAll();
    }

    @Override
    public void saveMajor(Major major) {
        majorRepository.save(major);
    }

    @Override
    public Major getMajorById(Long id) {
        return majorRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteMajor(Long id) {
        majorRepository.deleteById(id);
    }
}