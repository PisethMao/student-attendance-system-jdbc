package co.istad.jdbc.dao;

import co.istad.jdbc.config.DatabaseConfig;
import co.istad.jdbc.model.Student;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentDaoImpl implements StudentDao {
    @Override
    public int save(Student student) throws SQLException {
        String sql = """
                    INSERT INTO students (family_name, given_name, gender, dob, pob, course, study_time, created_date, is_deleted) VALUES (?, ?, ?, ?, ?, ?, ?, NOW(), FALSE);
                """;
        Connection connection = DatabaseConfig.getConnection();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, student.getFamilyName());
            preparedStatement.setString(2, student.getGivenName());
            preparedStatement.setString(3, student.getGender());
            preparedStatement.setDate(4, student.getDob() == null ? null : Date.valueOf(student.getDob()));
            preparedStatement.setString(5, student.getPob());
            preparedStatement.setString(6, student.getCourse());
            preparedStatement.setString(7, student.getStudyTime());
            return preparedStatement.executeUpdate();
        }
    }

    @Override
    public List<Student> findAll(int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        String sql = """
                     SELECT id, family_name, given_name, gender, dob, pob, course, study_time, created_date, is_deleted\s
                     FROM students
                     WHERE is_deleted = FALSE
                     ORDER BY id DESC\s
                     LIMIT ? OFFSET ?;
                \s""";
        List<Student> students = new ArrayList<>();
        try (Connection connection = DatabaseConfig.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, pageSize);
            preparedStatement.setInt(2, offset);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    Student student = new Student();
                    student.setId(resultSet.getLong("id"));
                    student.setFamilyName(resultSet.getString("family_name"));
                    student.setGivenName(resultSet.getString("given_name"));
                    student.setGender(resultSet.getString("gender"));
                    student.setDob(resultSet.getDate("dob") != null ? resultSet.getDate("dob").toLocalDate() : null);
                    student.setPob(resultSet.getString("pob"));
                    student.setCourse(resultSet.getString("course"));
                    student.setStudyTime(resultSet.getString("study_time"));
                    Timestamp created = resultSet.getTimestamp("created_date");
                    student.setCreatedAt(created == null ? null : created.toLocalDateTime());
                    student.setDeleted(resultSet.getBoolean("is_deleted"));
                    students.add(student);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching students with pagination", e);
        }
        return students;
    }

    @Override
    public int countAll() {
        String sql = """
                    SELECT COUNT(*) FROM students WHERE is_deleted = FALSE;
                """;
        try (Connection connection = DatabaseConfig.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql); ResultSet resultSet = preparedStatement.executeQuery()) {
            resultSet.next();
            return resultSet.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException("Error counting students", e);
        }
    }

    private Student mapRowToStudent(ResultSet resultSet) throws SQLException {
        Student student = new Student();
        student.setId(resultSet.getLong("id"));
        student.setFamilyName(resultSet.getString("family_name"));
        student.setGivenName(resultSet.getString("given_name"));
        student.setGender(resultSet.getString("gender"));
        LocalDate dob = resultSet.getDate("dob").toLocalDate();
        student.setDob(dob == null ? null : dob.atStartOfDay().toLocalDate());
        student.setPob(resultSet.getString("pob"));
        student.setCourse(resultSet.getString("course"));
        student.setStudyTime(resultSet.getString("study_time"));
        Timestamp created = resultSet.getTimestamp("created_date");
        student.setCreatedAt(created == null ? null : created.toLocalDateTime());
        student.setDeleted(resultSet.getBoolean("is_deleted"));
        return student;
    }

    @Override
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        String sql = """
                    SELECT * FROM students WHERE is_deleted = FALSE ORDER BY id DESC;
                """;
        try (Connection connection = DatabaseConfig.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql); ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                Student student = new Student();
                student.setId(resultSet.getLong("id"));
                student.setFamilyName(resultSet.getString("family_name"));
                student.setGivenName(resultSet.getString("given_name"));
                student.setGender(resultSet.getString("gender"));
                LocalDate localDate = resultSet.getDate("dob").toLocalDate();
                student.setDob(localDate == null ? null : localDate.atStartOfDay().toLocalDate());
                student.setPob(resultSet.getString("pob"));
                student.setCourse(resultSet.getString("course"));
                student.setStudyTime(resultSet.getString("study_time"));
                Timestamp created = resultSet.getTimestamp("created_date");
                student.setCreatedAt(created == null ? null : created.toLocalDateTime());
                student.setDeleted(resultSet.getBoolean("is_deleted"));
                students.add(student);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error fetching students" + e.getMessage(), e);
        }
        return students;
    }

    @Override
    public Optional<Student> findById(int id) {
        String sql = """
                    SELECT id, family_name, given_name, gender, dob, pob, course, study_time, created_date, is_deleted
                    FROM students WHERE id = ? AND is_deleted = FALSE;
                """;
        try (Connection connection = DatabaseConfig.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapRowToStudent(resultSet));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching student with id: " + id + e.getMessage(), e);
        }
    }

    @Override
    public boolean update(Student student) {
        String sql = """
                    UPDATE students SET family_name = ?, given_name = ?, gender = ?, dob = ?, pob = ?, course = ?, study_time = ? WHERE id = ?
                    AND is_deleted = FALSE;
                """;
        try (Connection connection = DatabaseConfig.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, student.getFamilyName());
            preparedStatement.setString(2, student.getGivenName());
            preparedStatement.setString(3, student.getGender());
            if (student.getDob() == null) {
                preparedStatement.setNull(4, Types.DATE);
            } else {
                preparedStatement.setDate(4, Date.valueOf(student.getDob()));
            }
            preparedStatement.setString(5, student.getPob());
            preparedStatement.setString(6, student.getCourse());
            preparedStatement.setString(7, student.getStudyTime());
            preparedStatement.setInt(8, Math.toIntExact(student.getId()));
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error updating student with id: " + student.getId() + e.getMessage(), e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = """
                    UPDATE students SET is_deleted = TRUE WHERE id = ? AND is_deleted = FALSE;
                """;
        try (Connection connection = DatabaseConfig.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting student with id: " + id + e.getMessage(), e);
        }
    }
}
