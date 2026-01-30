package co.istad.jdbc.model;

import java.time.LocalDate;

public class Attendance {
    private Long id;
    private Long studentId;
    private char status;
    private String remark;
    private LocalDate attendanceDate;

    public Attendance() {
    }

    public Attendance(Long id, Long studentId, char status, String remark, LocalDate attendanceDate) {
        this.id = id;
        this.studentId = studentId;
        this.status = status;
        this.remark = remark;
        this.attendanceDate = attendanceDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public char getStatus() {
        return status;
    }

    public void setStatus(char status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }
}
