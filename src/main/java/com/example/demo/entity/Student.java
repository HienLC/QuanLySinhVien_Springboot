package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@Entity
@Table(name = "STUDENTS")
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String studentCode; // Mã sinh viên
    private String fullName; // Họ và tên
    private String gender; // Giới tính

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthYear; // Ngày sinh
    private String idCard; // CCCD
    private String address; // Địa chỉ
    private String phoneNumber; // Số điện thoại

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate enrollmentDate; // Ngày vào trường
    private String academicYear; // Khóa học
    
    @ManyToOne
    @JoinColumn(name = "ACADEMIC_YEAR_ID")
    private AcademicYear academicYearObj;

    private String className; // Tên lớp

    @ManyToOne
    @JoinColumn(name = "CLASS_ID")
    private Classroom classroom;

    @ManyToOne
    @JoinColumn(name = "MAJOR_ID")
    private Major major;

    private Integer status; // Trạng thái
    private String emailAccount; // Email
    private String emailPassword; // Mật khẩu
}