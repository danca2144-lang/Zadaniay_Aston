package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student("Петров Петр", "А1", 1, Arrays.asList(4, 5, 3)));
        manager.addStudent(new Student("Иванов Иван", "A1", 1, Arrays.asList(2, 3, 2)));
        manager.addStudent(new Student("Сидоров Сидор", "А2", 2, Arrays.asList(4, 5, 5)));

        System.out.println("До обработки:");
        manager.printStudents(manager.getStudents(), 1);
        manager.removeStudentsWihtLowAverage();
        for (Student s : manager.getStudents()) {
            s.transferToNextCourse();
        }
        System.out.println("\nПосле обработки (курс 2): ");
        manager.printStudents(manager.getStudents(), 2);

        ClassBook classBook = new ClassBook();
        classBook.add("Иванов", "8 (999) 111-22-33");
        classBook.add("Петров", "8 (999) 222-11-33");
        classBook.add("Петров", "8 (999) 333-22-11");

        System.out.println("Телефоны фамилии Иванов:");
        for (String phone : classBook.get("Иванов")) {
            System.out.println(phone);
        }

        System.out.println("Телефоны фамилии Петров:");
        for (String phone : classBook.get("Петров")) {
            System.out.println(phone);
        }

        System.out.println("Телефон несуществующей фамилии:");
        for (String phone : classBook.get("Неизвестный")) {
            System.out.println(phone);
        }
    }
}

