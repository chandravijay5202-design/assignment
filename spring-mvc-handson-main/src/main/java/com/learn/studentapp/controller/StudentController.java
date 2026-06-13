package com.learn.studentapp.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.learn.studentapp.model.Student;
import com.learn.studentapp.service.StudentService;

import java.util.Arrays;
import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    private final List<String> courseList = Arrays.asList(
        "Java Full Stack",
        "Python Full Stack",
        "Data Science",
        "Cloud Computing",
        "Cyber Security",
        "DevOps"
    );

    @GetMapping("/")
    public String redirectToRegister() {
        return "redirect:/register";
    }

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("courses", courseList);
        return "register";
    }

    @PostMapping("/saveStudent")
    public String saveStudent(@Valid @ModelAttribute("student") Student student,
                              BindingResult result,
                              Model model) {
        if (result.hasErrors()) {
            model.addAttribute("courses", courseList);
            return "register";
        }
        studentService.saveStudent(student);
        model.addAttribute("student", student);
        return "success";
    }

    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students";
    }

    @ExceptionHandler(Exception.class)
    public String handleException(Exception ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }
}
