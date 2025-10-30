package com.mphasis.studentmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mphasis.studentmanagementsystem.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
