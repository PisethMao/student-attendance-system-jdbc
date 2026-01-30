package co.istad.jdbc.dao;

import co.istad.jdbc.model.Attendance;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Map;

public interface AttendanceDao {
    boolean upsert(Attendance attendance) throws SQLException;

    Map<Long, Attendance> findByDate(LocalDate date) throws SQLException;
}
