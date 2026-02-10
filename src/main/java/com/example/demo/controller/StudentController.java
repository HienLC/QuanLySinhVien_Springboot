package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.service.AcademicYearService;
import com.example.demo.service.ClassroomService;
import com.example.demo.service.MajorService;
import com.example.demo.service.StudentService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private MajorService majorService;

    @Autowired
    private ClassroomService classroomService;

    @Autowired
    private AcademicYearService academicYearService;

    @GetMapping
    public String listStudents(Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("majors", majorService.getAllMajors());
        model.addAttribute("classrooms", classroomService.getAllClassrooms());
        model.addAttribute("academicYears", academicYearService.getAll());
        model.addAttribute("student", new Student());
        return "student-management";
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public Student getStudentApi(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Student student) {
        studentService.save(student);
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        studentService.delete(id);
        return "redirect:/students";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}