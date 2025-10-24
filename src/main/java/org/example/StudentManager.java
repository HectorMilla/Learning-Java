package org.example;

import java.util.ArrayList;

public class StudentManager{
    ArrayList<Student> studentRecords = new ArrayList<Student>();


    public void addStudent(Student student) {
        this.studentRecords.add(student);
    }

}