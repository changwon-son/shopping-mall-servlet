package com.nhnacademy.jdbc.club.web;

import com.nhnacademy.jdbc.club.domain.ClubRegistration;
import com.nhnacademy.jdbc.club.service.ClubRegistrationService;
import com.nhnacademy.jdbc.club.service.impl.ClubRegistrationServiceImpl;
import com.nhnacademy.jdbc.club.service.ClubService;
import com.nhnacademy.jdbc.club.service.impl.ClubServiceImpl;
import com.nhnacademy.jdbc.student.service.StudentService;
import com.nhnacademy.jdbc.student.service.impl.StudentServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

@WebServlet(name = "clubRegistrationsServlet", urlPatterns = "/club-registrations")
@Slf4j
public class ClubRegistrationsServlet extends HttpServlet {

    private final ClubRegistrationService service = new ClubRegistrationServiceImpl();
    private final StudentService studentService = new StudentServiceImpl();
    private final ClubService clubService = new ClubServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<ClubRegistration> list = service.getRegistrations();
        req.setAttribute("registrations", list);
        req.getRequestDispatcher("/WEB-INF/views/club-registrations.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String studentId = req.getParameter("studentId");
        String clubId = req.getParameter("clubId");
        if (studentId != null) studentId = studentId.trim();
        if (clubId != null) clubId = clubId.trim();

        if (studentId == null || studentId.isEmpty() || clubId == null || clubId.isEmpty()) {
            req.setAttribute("error", "필수 파라미터(studentId, clubId)가 누락되었습니다.");
            forwardWithList(req, resp);
            return;
        }

        // 존재 여부 사전 검증
        if (studentService.getStudent(studentId).isEmpty()) {
            req.setAttribute("error", "존재하지 않는 학생입니다: " + studentId);
            forwardWithList(req, resp);
            return;
        }
        if (clubService.getClub(clubId).isEmpty()) {
            req.setAttribute("error", "존재하지 않는 동아리입니다: " + clubId);
            forwardWithList(req, resp);
            return;
        }

        try {
            service.register(studentId, clubId);
        } catch (RuntimeException e) {
            Throwable cause = e.getCause();
            if (cause instanceof SQLIntegrityConstraintViolationException) {
                req.setAttribute("error", "이미 가입되어 있거나 제약 조건을 위반했습니다.");
                forwardWithList(req, resp);
                return;
            }
            throw new ServletException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/club-registrations");
    }

    private void forwardWithList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<ClubRegistration> list = service.getRegistrations();
        req.setAttribute("registrations", list);
        req.getRequestDispatcher("/WEB-INF/views/club-registrations.jsp").forward(req, resp);
    }
}


