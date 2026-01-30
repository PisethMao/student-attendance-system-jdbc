package co.istad.jdbc.service;

import co.istad.jdbc.model.Attendance;

import java.time.LocalDate;
import java.util.Map;

public interface AttendanceService {
    Map<Long, Attendance> getAttendanceByDate(LocalDate date) throws Exception;

    boolean saveAttendance(Long studentId, LocalDate date, char status, String remark) throws Exception;
}
