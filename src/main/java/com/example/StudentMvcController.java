package com.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentMvcController {
    private final StudentRepository repo;
    public StudentMvcController(StudentRepository repo) { this.repo = repo; }

    @GetMapping({"/", "/students"})
    public String index(Model model) {
        model.addAttribute("students", repo.findAll());
        model.addAttribute("student", new Student());
        return "students";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        var s = repo.findById(id).orElseGet(Student::new);
        model.addAttribute("students", repo.findAll());
        model.addAttribute("student", s);
        return "students";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Student s) {
        repo.save(s);
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}
