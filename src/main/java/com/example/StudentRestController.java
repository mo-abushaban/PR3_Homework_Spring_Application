package com.example;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/api/students")
public class StudentRestController {
    private final StudentRepository repo;
    public StudentRestController(StudentRepository repo) { this.repo = repo; }

    @GetMapping public List<Student> all() { return repo.findAll(); }

    @PostMapping public Student create(@RequestBody Student s) { return repo.save(s); }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student s) {
        return repo.findById(id).map(st -> {
            st.setName(s.getName()); st.setMajor(s.getMajor()); st.setGrade(s.getGrade());
            return ResponseEntity.ok(repo.save(st));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
