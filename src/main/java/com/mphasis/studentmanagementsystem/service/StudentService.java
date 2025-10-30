package com.mphasis.studentmanagementsystem.service;

import java.util.List;

import com.mphasis.studentmanagementsystem.entity.Student;

public interface StudentService {
	List<Student> getAlStudents();
	
	Student saveStudent(Student student);
	
	Student getStudentById(Long id);
	
	Student updateStudent(Student student);
	void deleteStudentById(Long id);

}
