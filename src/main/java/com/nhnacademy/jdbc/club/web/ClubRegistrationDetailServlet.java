package com.nhnacademy.jdbc.club.web;

import com.nhnacademy.jdbc.club.service.ClubRegistrationService;
import com.nhnacademy.jdbc.club.service.impl.ClubRegistrationServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "clubRegistrationDetailServlet", urlPatterns = "/club-registrations/*")
public class ClubRegistrationDetailServlet extends HttpServlet {

    private final ClubRegistrationService service = new ClubRegistrationServiceImpl();

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String studentId = req.getParameter("studentId");
        String clubId = req.getParameter("clubId");
        if (studentId == null || clubId == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        service.unregister(studentId, clubId);
        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}


