package co.istad.jdbc.service;

import co.istad.jdbc.model.Student;

import java.sql.SQLException;
import java.util.List;

public interface StudentService {
    int create(Student student) throws SQLException;

    List<Student> findAll(int page, int pageSize);

    int countAll();

    boolean update(Student student);

    boolean delete(int id);

    Student requiredById(int id);

    List<Student> findAll();
}
