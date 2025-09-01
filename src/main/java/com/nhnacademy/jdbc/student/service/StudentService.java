package com.nhnacademy.jdbc.student.service;

import com.nhnacademy.jdbc.common.Page;
import com.nhnacademy.jdbc.student.domain.Student;

import java.util.Optional;

public interface StudentService {

    Page<Student> getStudents(int page, int size);

    Optional<Student> getStudent(String id);

    void createStudent(Student student);

    void deleteStudent(String id);
}


