package com.mphasis.studentmanagementsystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.mphasis.studentmanagementsystem.entity.Student;
import com.mphasis.studentmanagementsystem.repository.StudentRepository;

@SpringBootApplication
public class StudentManagementSystemApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementSystemApplication.class, args);
	}
	
	@Autowired
	private StudentRepository studentRepository;

	@Override
	public void run(String... args) throws Exception {
//		Student student1= new Student( "Priyanka","H N","pri123@gmail.com");
//		studentRepository.save(student1);
//		Student student2= new Student( "Yashwanth","H N","yash3@gmail.com");
//		studentRepository.save(student2);
//		Student student3= new Student( "Pushpa","Hiravanner","push45@gmail.com");
//		studentRepository.save(student3);
		// TODO Auto-generated method stub
		
	}

}
