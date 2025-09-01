package com.nhnacademy.jdbc.student.service.impl;

import com.nhnacademy.jdbc.common.Page;
import com.nhnacademy.jdbc.student.domain.Student;
import com.nhnacademy.jdbc.student.repository.StudentRepository;
import com.nhnacademy.jdbc.student.repository.impl.StudentRepositoryImpl;
import com.nhnacademy.jdbc.student.service.StudentService;
import com.nhnacademy.jdbc.util.DbUtils;
import lombok.extern.slf4j.Slf4j;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

@Slf4j
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository = new StudentRepositoryImpl();

    @Override
    public Page<Student> getStudents(int page, int size) {
        log.debug("getStudents called: page={}, size={}", page, size);
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            Page<Student> pageResult = studentRepository.findAll(connection, page, size);
            log.debug("getStudents result: contentSize={}, total={}", pageResult.getContent().size(), pageResult.getTotalCount());
            return pageResult;
        } catch (SQLException e) {
            log.error("getStudents error", e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Student> getStudent(String id) {
        log.debug("getStudent called: id={}", id);
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            Optional<Student> result = studentRepository.findById(connection, id);
            log.debug("getStudent result present={}", result.isPresent());
            return result;
        } catch (SQLException e) {
            log.error("getStudent error: id={}", id, e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void createStudent(Student student) {
        log.debug("createStudent called: {}", student);
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            int affected = studentRepository.save(connection, student);
            log.debug("createStudent affectedRows={}", affected);
        } catch (SQLException e) {
            log.error("createStudent error: {}", student, e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteStudent(String id) {
        log.debug("deleteStudent called: id={}", id);
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            int affected = studentRepository.deleteById(connection, id);
            log.debug("deleteStudent affectedRows={}", affected);
        } catch (SQLException e) {
            log.error("deleteStudent error: id={}", id, e);
            throw new RuntimeException(e);
        }
    }
}


