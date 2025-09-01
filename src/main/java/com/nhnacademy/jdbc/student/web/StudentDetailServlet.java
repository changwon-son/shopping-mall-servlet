package com.nhnacademy.jdbc.student.web;

import com.nhnacademy.jdbc.student.domain.Student;
import com.nhnacademy.jdbc.student.repository.StudentRepository;
import com.nhnacademy.jdbc.student.repository.impl.StudentRepositoryImpl;
import com.nhnacademy.jdbc.util.DbUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.util.Optional;

@WebServlet(name = "studentDetailServlet", urlPatterns = "/students/*")
public class StudentDetailServlet extends HttpServlet {

    private final StudentRepository studentRepository = new StudentRepositoryImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String pathInfo = req.getPathInfo(); // /{id}
        if (pathInfo == null || pathInfo.length() <= 1) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String id = pathInfo.substring(1);

        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            Optional<Student> student = studentRepository.findById(connection, id);
            if (student.isEmpty()) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            req.setAttribute("student", student.get());
            req.getRequestDispatcher("/WEB-INF/views/student-detail.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.length() <= 1) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        String id = pathInfo.substring(1);
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            studentRepository.deleteById(connection, id);
        } catch (Exception e) {
            throw new ServletException(e);
        }

        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }

    // doPost에서는 삭제를 처리하지 않습니다.
}


