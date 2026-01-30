package co.istad.jdbc.service;

import co.istad.jdbc.dao.AttendanceDao;
import co.istad.jdbc.model.Attendance;

import java.time.LocalDate;
import java.util.Map;

public class AttendanceServiceImpl implements AttendanceService {
    private final AttendanceDao attendanceDao;

    public AttendanceServiceImpl(AttendanceDao attendanceDao) {
        this.attendanceDao = attendanceDao;
    }

    @Override
    public Map<Long, Attendance> getAttendanceByDate(LocalDate date) throws Exception {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        return attendanceDao.findByDate(date);
    }

    @Override
    public boolean saveAttendance(Long studentId, LocalDate date, char status, String remark) throws Exception {
        if (studentId == null || studentId <= 0) {
            throw new IllegalArgumentException("Student ID cannot be null or negative");
        }
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        char s = Character.toUpperCase(status);
        if ("CAPL".indexOf(s) == -1) {
            throw new IllegalArgumentException("Status must be one of C, A, P, L");
        }
        String remarkTrimmed = (remark == null || remark.isBlank()) ? null : remark.trim();
        Attendance attendance = new Attendance();
        attendance.setStudentId(studentId);
        attendance.setAttendanceDate(date);
        attendance.setStatus(s);
        attendance.setRemark(remarkTrimmed);
        return attendanceDao.upsert(attendance);
    }
}
