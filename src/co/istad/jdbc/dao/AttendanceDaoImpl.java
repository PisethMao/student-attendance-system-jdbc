package co.istad.jdbc.dao;

import co.istad.jdbc.config.DatabaseConfig;
import co.istad.jdbc.model.Attendance;

import java.sql.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class AttendanceDaoImpl implements AttendanceDao {
    @Override
    public boolean upsert(Attendance attendance) throws SQLException {
        String sql = """
                     INSERT INTO attendance (student_id, status, remark, attendance_date)\s
                     VALUES (?, ?, ?, ?)\s
                     ON CONFLICT (student_id, attendance_date)\s
                     DO UPDATE SET status = EXCLUDED.status, remark = EXCLUDED.remark
                \s""";
        try (Connection connection = DatabaseConfig.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, attendance.getStudentId());
            preparedStatement.setString(2, attendance.getStatus() + "");
            preparedStatement.setString(3, attendance.getRemark());
            preparedStatement.setDate(4, Date.valueOf(attendance.getAttendanceDate()));
            return preparedStatement.executeUpdate() > 0;
        }
    }

    @Override
    public Map<Long, Attendance> findByDate(LocalDate date) throws SQLException {
        String sql = """
                     SELECT id, student_id, status, remark, attendance_date\s
                     FROM attendance WHERE attendance_date = ?;
                \s""";
        Map<Long, Attendance> attendanceMap = new HashMap<>();
        try (Connection connection = DatabaseConfig.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setDate(1, Date.valueOf(date));
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    Attendance attendance = new Attendance();
                    attendance.setId(resultSet.getLong("id"));
                    attendance.setStudentId(resultSet.getLong("student_id"));
                    attendance.setStatus(resultSet.getString("status").charAt(0));
                    attendance.setRemark(resultSet.getString("remark"));
                    attendance.setAttendanceDate(resultSet.getDate("attendance_date").toLocalDate());
                    attendanceMap.put(attendance.getStudentId(), attendance);
                }
            }
        }
        return attendanceMap;
    }
}
