package co.istad.jdbc.dao;

import co.istad.jdbc.model.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface StudentDao {
    int save(Student student) throws SQLException;

    List<Student> findAll(int page, int pageSize);

    int countAll();

    List<Student> findAll();

    Optional<Student> findById(int id);

    boolean update(Student student);

    boolean delete(int id);
}
