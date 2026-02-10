package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import java.util.List;

@Entity
@Table(name = "MAJORS")
@Data
public class Major {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "MAJOR_NAME")
    private String majorName; // Tên chuyên ngành

    @JsonIgnore
    @OneToMany(mappedBy = "major", cascade = CascadeType.ALL)
    @ToString.Exclude
    private List<Student> students;
}