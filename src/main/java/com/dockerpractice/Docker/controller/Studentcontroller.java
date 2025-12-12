package com.dockerpractice.Docker.controller;

import com.dockerpractice.Docker.entity.Student;
import com.dockerpractice.Docker.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class Studentcontroller {
    private final StudentRepository repo;
    public Studentcontroller(StudentRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Student> all() { return repo.findAll(); }

    @GetMapping("/{id}")
    public Student one(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }

    @PostMapping
    public Student create(@RequestBody Student s) { return repo.save(s); }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student s) {
        Student existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        existing.setName(s.getName());
        existing.setMarks(s.getMarks());
        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
