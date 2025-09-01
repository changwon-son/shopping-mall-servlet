package com.nhnacademy.jdbc.club.domain;

import java.util.Objects;

public class ClubRegistration {
    private final String studentId;
    private final String clubId;

    public ClubRegistration(String studentId, String clubId) {
        this.studentId = studentId;
        this.clubId = clubId;
    }

    public String getStudentId() { return studentId; }
    public String getClubId() { return clubId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ClubRegistration that = (ClubRegistration) o;
        return Objects.equals(studentId, that.studentId) && Objects.equals(clubId, that.clubId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId, clubId);
    }
}


