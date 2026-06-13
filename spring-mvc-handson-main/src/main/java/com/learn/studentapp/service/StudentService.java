package com.learn.studentapp.service;

import org.springframework.stereotype.Service;

import com.learn.studentapp.model.Student;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private List<Student> studentList = new ArrayList<>();

    public void saveStudent(Student student) {
        studentList.add(student);
    }

    public List<Student> getAllStudents() {
        return studentList;
    }
}
