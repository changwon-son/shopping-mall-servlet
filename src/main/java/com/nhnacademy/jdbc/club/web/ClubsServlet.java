package com.nhnacademy.jdbc.club.web;

import com.nhnacademy.jdbc.club.domain.Club;
import com.nhnacademy.jdbc.club.service.ClubService;
import com.nhnacademy.jdbc.club.service.impl.ClubServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "clubsServlet", urlPatterns = "/clubs")
@Slf4j
public class ClubsServlet extends HttpServlet {

    private final ClubService clubService = new ClubServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        log.info("HTTP GET {}", req.getRequestURI());

        List<Club> clubs = clubService.getClubs();
        req.setAttribute("clubs", clubs);
        log.debug("clubs size={}", clubs.size());

        req.getRequestDispatcher("/WEB-INF/views/clubs.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String id = req.getParameter("id");
        String name = req.getParameter("name");
        log.info("HTTP POST {} id={}, name={}", req.getRequestURI(), id, name);

        if (id == null || name == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "필수 파라미터 누락");
            return;
        }

        clubService.createClub(new Club(id, name));
        resp.sendRedirect(req.getContextPath() + "/clubs");
    }
}


