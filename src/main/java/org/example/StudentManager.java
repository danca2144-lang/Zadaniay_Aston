package org.example;

import java.util.*;

public class StudentManager {
    private Set<Student> students = new HashSet<>();

    public void removeStudentsWihtLowAverage() {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getAvarage() < 3) {
                iterator.remove();
            }
        }
    }
    public void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println("Студент курса " + course + ": " + student.getName());
            }
        }
    }
    public void addStudent(Student student) {
        students.add(student);
    }
    public Set<Student> getStudents() {
        return students;
    }
}
