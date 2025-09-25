package com.example;

import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class StudentGraphqlController {
    private final StudentRepository repo;
    public StudentGraphqlController(StudentRepository repo) { this.repo = repo; }

    @QueryMapping public List<Student> students() { return repo.findAll(); }
    @QueryMapping public List<Student> byMajor(@Argument String major) { return repo.findByMajorIgnoreCase(major); }
    @QueryMapping public List<Student> excellent(@Argument Double min) { return repo.findByGradeGreaterThanEqualOrderByGradeDesc(min); }

    @MutationMapping
    public Student createStudent(@Argument String name, @Argument String major, @Argument Double grade) {
        return repo.save(Student.builder().name(name).major(major).grade(grade).build());
    }
}
