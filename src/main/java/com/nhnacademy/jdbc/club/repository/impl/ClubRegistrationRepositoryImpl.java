package com.nhnacademy.jdbc.club.repository.impl;

import com.nhnacademy.jdbc.club.domain.ClubRegistration;
import com.nhnacademy.jdbc.club.repository.ClubRegistrationRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClubRegistrationRepositoryImpl implements ClubRegistrationRepository {
    @Override
    public int save(Connection connection, ClubRegistration registration) {
        String sql = "insert into jdbc_club_registrations(student_id, club_id) values(?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, registration.getStudentId());
            ps.setString(2, registration.getClubId());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int delete(Connection connection, String studentId, String clubId) {
        String sql = "delete from jdbc_club_registrations where student_id=? and club_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, studentId);
            ps.setString(2, clubId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ClubRegistration> findAll(Connection connection) {
        String sql = "select student_id, club_id from jdbc_club_registrations";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<ClubRegistration> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new ClubRegistration(
                        rs.getString("student_id"),
                        rs.getString("club_id")
                ));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}


