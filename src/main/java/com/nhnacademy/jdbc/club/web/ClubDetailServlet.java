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
import java.util.Optional;

@WebServlet(name = "clubDetailServlet", urlPatterns = "/clubs/*")
@Slf4j
public class ClubDetailServlet extends HttpServlet {

    private final ClubService clubService = new ClubServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        log.info("HTTP GET {} pathInfo={}", req.getRequestURI(), pathInfo);
        if (pathInfo == null || pathInfo.length() <= 1) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        String id = pathInfo.substring(1);

        Optional<Club> club = clubService.getClub(id);
        if (club.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        req.setAttribute("club", club.get());
        req.getRequestDispatcher("/WEB-INF/views/club-detail.jsp").forward(req, resp);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.length() <= 1) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        String id = pathInfo.substring(1);
        clubService.deleteClub(id);
        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}


