package co.istad.jdbc.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Student {
    private Long id;
    private String familyName;
    private String givenName;
    private String gender;
    private LocalDate dob;
    private String pob;
    private String course;
    private String studyTime;
    private LocalDateTime createdAt;
    private boolean isDeleted;

    public Student() {
    }

    public Student(Long id, String familyName, String givenName, String gender, LocalDate dob, String pob, String course, String studyTime, LocalDateTime createdAt, boolean isDeleted) {
        this.id = id;
        this.familyName = familyName;
        this.givenName = givenName;
        this.gender = gender;
        this.dob = dob;
        this.pob = pob;
        this.course = course;
        this.studyTime = studyTime;
        this.createdAt = createdAt;
        this.isDeleted = isDeleted;
    }

    public Student(String familyName, String givenName, String gender, LocalDate dob, String pob, String course, String studyTime) {
        this.familyName = familyName;
        this.givenName = givenName;
        this.gender = gender;
        this.dob = dob;
        this.pob = pob;
        this.course = course;
        this.studyTime = studyTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFamilyName() {
        return familyName;
    }

    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }

    public String getGivenName() {
        return givenName;
    }

    public void setGivenName(String givenName) {
        this.givenName = givenName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getPob() {
        return pob;
    }

    public void setPob(String pob) {
        this.pob = pob;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getStudyTime() {
        return studyTime;
    }

    public void setStudyTime(String studyTime) {
        this.studyTime = studyTime;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }
}
