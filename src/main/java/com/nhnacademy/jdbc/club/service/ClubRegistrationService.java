package com.nhnacademy.jdbc.club.service;

import com.nhnacademy.jdbc.club.domain.ClubRegistration;

import java.util.List;

public interface ClubRegistrationService {
    List<ClubRegistration> getRegistrations();
    void register(String studentId, String clubId);
    void unregister(String studentId, String clubId);
}


