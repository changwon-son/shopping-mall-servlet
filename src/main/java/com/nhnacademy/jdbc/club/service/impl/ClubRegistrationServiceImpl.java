package com.nhnacademy.jdbc.club.service.impl;

import com.nhnacademy.jdbc.club.domain.ClubRegistration;
import com.nhnacademy.jdbc.club.repository.ClubRegistrationRepository;
import com.nhnacademy.jdbc.club.repository.impl.ClubRegistrationRepositoryImpl;
import com.nhnacademy.jdbc.club.service.ClubRegistrationService;
import com.nhnacademy.jdbc.util.DbUtils;
import lombok.extern.slf4j.Slf4j;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@Slf4j
public class ClubRegistrationServiceImpl implements ClubRegistrationService {

    private final ClubRegistrationRepository repository = new ClubRegistrationRepositoryImpl();

    @Override
    public List<ClubRegistration> getRegistrations() {
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            return repository.findAll(connection);
        } catch (SQLException e) {
            log.error("getRegistrations error", e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void register(String studentId, String clubId) {
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            repository.save(connection, new ClubRegistration(studentId, clubId));
        } catch (SQLException e) {
            log.error("register error studentId={}, clubId={}", studentId, clubId, e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void unregister(String studentId, String clubId) {
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            repository.delete(connection, studentId, clubId);
        } catch (SQLException e) {
            log.error("unregister error studentId={}, clubId={}", studentId, clubId, e);
            throw new RuntimeException(e);
        }
    }
}


