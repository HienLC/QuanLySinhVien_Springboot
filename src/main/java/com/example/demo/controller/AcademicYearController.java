package com.example.demo.controller;

import com.example.demo.entity.AcademicYear;
import com.example.demo.service.AcademicYearService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/academic-years")
public class AcademicYearController {

    @Autowired
    private AcademicYearService academicYearService;

    @GetMapping
    public String listAcademicYears(Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        List<AcademicYear> list = academicYearService.getAll();
        model.addAttribute("years", list);
        model.addAttribute("academicYear", new AcademicYear());
        return "academic-year-management";
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public AcademicYear getAcademicYearApi(@PathVariable Long id) {
        return academicYearService.getById(id);
    }

    @PostMapping("/save")
    public String saveAcademicYear(@ModelAttribute AcademicYear academicYear) {
        academicYearService.save(academicYear);
        return "redirect:/academic-years";
    }

    @GetMapping("/delete/{id}")
    public String deleteAcademicYear(@PathVariable Long id) {
        academicYearService.delete(id);
        return "redirect:/academic-years";
    }
}