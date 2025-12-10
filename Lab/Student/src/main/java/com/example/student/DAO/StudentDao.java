package com.example.student.DAO;

import com.example.student.model.Student;
import java.util.List;

public interface StudentDao {
    List<Student> getAllStudents();
    void updateStudent(Student student);
    void deleteStudent(int rollNo);
    void addStudent(Student student);
}