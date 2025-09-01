package com.nhnacademy.jdbc.club.service;

import com.nhnacademy.jdbc.club.domain.Club;

import java.util.List;
import java.util.Optional;

public interface ClubService {
    List<Club> getClubs();
    Optional<Club> getClub(String id);
    void createClub(Club club);
    void deleteClub(String id);
}


