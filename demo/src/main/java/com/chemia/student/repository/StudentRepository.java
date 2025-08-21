package com.chemia.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chemia.student.entity.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
    Optional<Student> findByRollNumber(Long rollNumber);
    List<Student> findByNameContainingIgnoreCase(String name);
}
