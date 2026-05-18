package org.example;

import org.example.dao.StudentDao;
import org.example.entity.Homework;
import org.example.entity.Student;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        StudentDao studentDao = new StudentDao();

        Student student = new Student();
        student.setFirstName("Ivan");
        student.setLastName("Petrenko");
        student.setEmail("ivan.petrenko@gmail.com");

        Homework homework = new Homework();
        homework.setDescription("Learn JPA and Hibernate");
        homework.setDeadline(LocalDate.now().plusDays(7));
        homework.setMark(95);

        student.addHomework(homework);

        studentDao.save(student);

        System.out.println("Student saved successfully!");
    }
}