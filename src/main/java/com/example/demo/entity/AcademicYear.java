package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import java.util.List;

@Entity
@Table(name = "ACADEMIC_YEARS")
@Data
public class AcademicYear {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "YEAR_NAME", nullable = false)
    private String yearName;
    
    @OneToMany(mappedBy = "academicYearObj", cascade = CascadeType.ALL)
    @JsonIgnore
    @ToString.Exclude
    private List<Student> students;
}