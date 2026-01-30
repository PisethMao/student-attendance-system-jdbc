package co.istad.jdbc;

import co.istad.jdbc.config.DatabaseConfig;
import co.istad.jdbc.dao.AttendanceDao;
import co.istad.jdbc.dao.AttendanceDaoImpl;
import co.istad.jdbc.dao.StudentDao;
import co.istad.jdbc.dao.StudentDaoImpl;
import co.istad.jdbc.service.AttendanceService;
import co.istad.jdbc.service.AttendanceServiceImpl;
import co.istad.jdbc.service.StudentService;
import co.istad.jdbc.service.StudentServiceImpl;
import co.istad.jdbc.util.ConsoleFx;
import co.istad.jdbc.view.AppView;
import co.istad.jdbc.view.AttendanceView;
import co.istad.jdbc.view.StudentView;

import java.sql.Connection;
import java.sql.SQLException;

import static co.istad.jdbc.util.ConsoleColor.*;

public class StudentAttendanceApp {
    static void main() {
        ConsoleFx.pulseTitle("Student Attendance", 4);
        ConsoleFx.progressBar("Booting", 40, 900);
        ConsoleFx.Spinner c = ConsoleFx.spinner(GREEN + BOLD + "Connecting to database..." + RESET);
        try (Connection conn = DatabaseConfig.getConnection()) {
            if (!conn.isValid(2)) {
                throw new java.sql.SQLException("Connection is not valid");
            }
        } catch (SQLException e) {
            c.stop("FAILED");
            System.out.println("Database connection failed: " + e.getMessage());
            return;
        }
        ConsoleFx.sleep(1000);
        c.stop(GREEN + BOLD + "Database connected." + RESET);
        ConsoleFx.sleep(1000);
        ConsoleFx.clearScreen();
        StudentDao studentDao = new StudentDaoImpl();
        StudentService studentService = new StudentServiceImpl(studentDao);
        AttendanceDao attendanceDao = new AttendanceDaoImpl();
        AttendanceService attendanceService = new AttendanceServiceImpl(attendanceDao);
        StudentView studentView = new StudentView(studentService);
        AttendanceView attendanceView = new AttendanceView(attendanceService, studentService);
        AppView appView = new AppView(studentView, attendanceView);
        appView.start();
    }
}
