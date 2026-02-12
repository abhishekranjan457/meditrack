
package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import java.util.Scanner;

public class StudentService {
    private final StudentRepository repo = new StudentRepository();

    public void addStudent(Scanner sc) {
        System.out.print("First name: ");
        String first = sc.nextLine();
        System.out.print("Last name: ");
        String last = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Batch: ");
        String batch = sc.nextLine();

        repo.save(new Student(IdGenerator.nextStudentId(), first, last, email, batch));
        System.out.println("Student added!");
    }

    public void listStudents() {
        repo.findAll().forEach(System.out::println);
    }
}
