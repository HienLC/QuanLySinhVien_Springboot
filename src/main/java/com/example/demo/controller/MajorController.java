package com.example.demo.controller;

import com.example.demo.entity.Major;
import com.example.demo.service.MajorService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/majors")
public class MajorController {

    @Autowired
    private MajorService majorService;

    @GetMapping
    public String listMajors(Model model) {
        model.addAttribute("majors", majorService.getAllMajors());
        model.addAttribute("major", new Major());
        return "major-management";
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public Major getMajorApi(@PathVariable Long id) {
        return majorService.getMajorById(id);
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Major major) {
        majorService.saveMajor(major);
        return "redirect:/majors";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        majorService.deleteMajor(id);
        return "redirect:/majors";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}