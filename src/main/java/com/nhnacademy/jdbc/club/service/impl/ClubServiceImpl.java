package com.nhnacademy.jdbc.club.service.impl;

import com.nhnacademy.jdbc.club.domain.Club;
import com.nhnacademy.jdbc.club.repository.ClubRepository;
import com.nhnacademy.jdbc.club.repository.impl.ClubRepositoryImpl;
import com.nhnacademy.jdbc.club.service.ClubService;
import com.nhnacademy.jdbc.util.DbUtils;
import lombok.extern.slf4j.Slf4j;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Slf4j
public class ClubServiceImpl implements ClubService {

    private final ClubRepository clubRepository = new ClubRepositoryImpl();

    @Override
    public List<Club> getClubs() {
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            return clubRepository.findAll(connection);
        } catch (SQLException e) {
            log.error("getClubs error", e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Club> getClub(String id) {
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            return clubRepository.findById(connection, id);
        } catch (SQLException e) {
            log.error("getClub error id={}", id, e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void createClub(Club club) {
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            clubRepository.save(connection, club);
        } catch (SQLException e) {
            log.error("createClub error {}", club, e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteClub(String id) {
        try (Connection connection = DbUtils.getDataSource().getConnection()) {
            clubRepository.deleteById(connection, id);
        } catch (SQLException e) {
            log.error("deleteClub error id={}", id, e);
            throw new RuntimeException(e);
        }
    }
}


