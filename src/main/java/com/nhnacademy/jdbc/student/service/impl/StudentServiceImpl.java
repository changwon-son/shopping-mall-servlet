package com.nhnacademy.jdbc.student.service.impl;

import com.nhnacademy.jdbc.common.Page;
import com.nhnacademy.jdbc.student.domain.Student;
import com.nhnacademy.jdbc.student.repository.StudentRepository;
import com.nhnacademy.jdbc.student.repository.impl.StudentRepositoryImpl;
import com.nhnacademy.jdbc.student.service.StudentService;
import com.nhnacademy.jdbc.util.DbUtils;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository = new StudentRepositoryImpl();

    @Override
    public Page<Student> getStudents(int page, int size) {
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            return studentRepository.findAll(connection, page, size);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Student> getStudent(String id) {
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            return studentRepository.findById(connection, id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void createStudent(Student student) {
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            studentRepository.save(connection, student);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteStudent(String id) {
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            studentRepository.deleteById(connection, id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}


