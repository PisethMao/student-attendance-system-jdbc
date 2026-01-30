package co.istad.jdbc.service;

import co.istad.jdbc.dao.StudentDao;
import co.istad.jdbc.model.Student;

import java.sql.SQLException;
import java.util.List;

public class StudentServiceImpl implements StudentService {
    private final StudentDao studentDao;

    public StudentServiceImpl(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    @Override
    public int create(Student student) throws SQLException {
        return studentDao.save(student);
    }

    @Override
    public List<Student> findAll(int page, int pageSize) {
        return studentDao.findAll(page, pageSize);
    }

    @Override
    public int countAll() {
        return studentDao.countAll();
    }

    @Override
    public boolean update(Student student) {
        return studentDao.update(student);
    }

    @Override
    public boolean delete(int id) {
        return studentDao.delete(id);
    }

    @Override
    public Student requiredById(int id) {
        return studentDao.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
    }

    @Override
    public List<Student> findAll() {
        return studentDao.findAll();
    }
}
