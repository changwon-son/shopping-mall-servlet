package com.nhnacademy.jdbc.student.web;

import com.nhnacademy.jdbc.common.Page;
import com.nhnacademy.jdbc.student.domain.Student;
import com.nhnacademy.jdbc.student.service.StudentService;
import com.nhnacademy.jdbc.student.service.impl.StudentServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@WebServlet(name = "studentsServlet", urlPatterns = "/students")
@Slf4j
public class StudentsServlet extends HttpServlet {

    private final StudentService studentService = new StudentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        int page = parseIntOrDefault(req.getParameter("page"), 1);
        int size = parseIntOrDefault(req.getParameter("size"), 10);
        log.info("HTTP GET {}{} page={}, size={}", req.getRequestURI(), req.getQueryString() == null ? "" : ("?" + req.getQueryString()), page, size);

        Page<Student> result = studentService.getStudents(page, size);
        long total = result.getTotalCount();
        long totalPages = (total + size - 1) / size;

        req.setAttribute("students", result.getContent());
        req.setAttribute("page", page);
        req.setAttribute("size", size);
        req.setAttribute("total", total);
        req.setAttribute("totalPages", totalPages);

        log.debug("students list resolved: contentSize={}, total={}, totalPages={}", result.getContent().size(), total, totalPages);
        req.getRequestDispatcher("/WEB-INF/views/students.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String genderParam = req.getParameter("gender");
        String ageParam = req.getParameter("age");
        log.info("HTTP POST {} id={}, name={}, gender={}, age={}", req.getRequestURI(), id, name, genderParam, ageParam);

        if (id == null || name == null || genderParam == null || ageParam == null) {
            log.warn("create student failed: missing params id={}, name={}, gender={}, age={}", id, name, genderParam, ageParam);
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "필수 파라미터 누락");
            return;
        }

        int age = parseIntOrDefault(ageParam, -1);
        if (age < 0) {
            log.warn("create student failed: invalid age value: {}", ageParam);
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "나이 값 오류");
            return;
        }

        Student student = new Student(id, name, Student.GENDER.valueOf(genderParam), age);
        studentService.createStudent(student);
        log.info("student created: id={}, name={}, gender={}, age={}", id, name, genderParam, age);

        String redirectUrl = req.getContextPath() + "/students";
        log.debug("redirect: {}", redirectUrl);
        resp.sendRedirect(redirectUrl);
    }

    private int parseIntOrDefault(String param, int defaultValue) {
        try {
            return Integer.parseInt(param);
        } catch (Exception e) {
            return defaultValue;
        }
    }
}


