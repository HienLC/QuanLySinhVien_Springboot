package com.example.demo.controller;

import com.example.demo.entity.Classroom;
import com.example.demo.service.ClassroomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/classrooms")
public class ClassroomController {

    @Autowired
    private ClassroomService classroomService;

    @GetMapping
    public String listClassrooms(Model model) {
        model.addAttribute("classrooms", classroomService.getAllClassrooms());
        model.addAttribute("classroom", new Classroom());
        return "classroom-management";
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public Classroom getClassroomApi(@PathVariable Long id) {
        return classroomService.getById(id);
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Classroom classroom, RedirectAttributes ra) {
        try {
            classroomService.save(classroom);
            ra.addFlashAttribute("message", "Lưu thông tin lớp học thành công!");
            ra.addFlashAttribute("messageType", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("message", "Lỗi khi lưu lớp học: " + e.getMessage());
            ra.addFlashAttribute("messageType", "danger");
        }
        return "redirect:/classrooms";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            classroomService.delete(id);
            ra.addFlashAttribute("message", "Xóa lớp học thành công!");
            ra.addFlashAttribute("messageType", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("message", "Không thể xóa lớp học: " + e.getMessage());
            ra.addFlashAttribute("messageType", "danger");
        }
        return "redirect:/classrooms";
    }
}