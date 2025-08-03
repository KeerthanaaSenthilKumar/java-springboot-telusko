package com.example.spring_data_jpa_ex;

import com.example.spring_data_jpa_ex.models.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringDataJpaExApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringDataJpaExApplication.class, args);

		StudentRepo repo = context.getBean(StudentRepo.class);
//
//		Student s1 = context.getBean(Student.class);
//		Student s2 = context.getBean(Student.class);
		Student s3 = context.getBean(Student.class);
//
//		s1.setRollNo(101);
//		s1.setName("Kee");
//		s1.setMarks(99);
//
//		s2.setRollNo(102);
//		s2.setName("Suu");
//		s2.setMarks(98);

		s3.setRollNo(103);
		s3.setName("Muu");
		s3.setMarks(100);
//
//		repo.save(s1);
//		repo.save(s2);
		repo.save(s3);

		System.out.println(repo.findAll());

//		System.out.println(repo.findById(101));
//		System.out.println(repo.findByName("kee"));
		System.out.println(repo.findByMarksGreaterThan(98));
		repo.delete(s3);

	}

}
