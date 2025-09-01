package com.nhnacademy.jdbc.club.repository;

import com.nhnacademy.jdbc.club.domain.Club;

import java.sql.Connection;
import java.util.List;
import java.util.Optional;

public interface ClubRepository {
    int save(Connection connection, Club club);
    Optional<Club> findById(Connection connection, String id);
    List<Club> findAll(Connection connection);
    int deleteById(Connection connection, String id);
}


