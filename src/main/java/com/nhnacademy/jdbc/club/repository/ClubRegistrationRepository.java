package com.nhnacademy.jdbc.club.repository;

import com.nhnacademy.jdbc.club.domain.ClubRegistration;

import java.sql.Connection;
import java.util.List;

public interface ClubRegistrationRepository {
    int save(Connection connection, ClubRegistration registration);
    int delete(Connection connection, String studentId, String clubId);
    List<ClubRegistration> findAll(Connection connection);
}


