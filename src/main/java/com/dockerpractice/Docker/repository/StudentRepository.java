package com.dockerpractice.Docker.repository;

import com.dockerpractice.Docker.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> { }
