package com.nhnacademy.jdbc.club.repository.impl;

import com.nhnacademy.jdbc.club.domain.Club;
import com.nhnacademy.jdbc.club.repository.ClubRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClubRepositoryImpl implements ClubRepository {
    @Override
    public int save(Connection connection, Club club) {
        String sql = "insert into jdbc_club(club_id, club_name) values(?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, club.getId());
            ps.setString(2, club.getName());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Club> findById(Connection connection, String id) {
        String sql = "select club_id, club_name, club_created_at from jdbc_club where club_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Club(
                            rs.getString("club_id"),
                            rs.getString("club_name"),
                            rs.getTimestamp("club_created_at").toLocalDateTime()
                    ));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Club> findAll(Connection connection) {
        String sql = "select club_id, club_name, club_created_at from jdbc_club order by club_created_at desc";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Club> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Club(
                        rs.getString("club_id"),
                        rs.getString("club_name"),
                        rs.getTimestamp("club_created_at").toLocalDateTime()
                ));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int deleteById(Connection connection, String id) {
        String sql = "delete from jdbc_club where club_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}


