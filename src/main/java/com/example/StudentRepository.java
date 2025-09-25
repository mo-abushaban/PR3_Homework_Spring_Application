package com.example;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByMajorIgnoreCase(String major);
    List<Student> findByGradeGreaterThanEqualOrderByGradeDesc(double g);
    List<Student> findByGradeGreaterThanEqualOrderByNameAsc(double g);
}
