package com.nhnacademy.jdbc.student.web;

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
import java.util.Optional;

@WebServlet(name = "studentDetailServlet", urlPatterns = "/students/*")
@Slf4j
public class StudentDetailServlet extends HttpServlet {

    private final StudentService studentService = new StudentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String pathInfo = req.getPathInfo(); // /{id}
        log.info("HTTP GET {} pathInfo={}", req.getRequestURI(), pathInfo);
        if (pathInfo == null || pathInfo.length() <= 1) {
            log.warn("student detail get: pathInfo empty");
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String id = pathInfo.substring(1);
        log.debug("find student by id={}", id);
        Optional<Student> student = studentService.getStudent(id);
        if (student.isEmpty()) {
            log.warn("student not found: id={}", id);
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        req.setAttribute("student", student.get());
        log.debug("student detail resolved: {}", student.get());
        req.getRequestDispatcher("/WEB-INF/views/student-detail.jsp").forward(req, resp);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        log.info("HTTP DELETE {} pathInfo={}", req.getRequestURI(), pathInfo);
        if (pathInfo == null || pathInfo.length() <= 1) {
            log.warn("student delete: pathInfo empty");
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        String id = pathInfo.substring(1);
        log.debug("delete student id={}", id);
        studentService.deleteStudent(id);

        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}


