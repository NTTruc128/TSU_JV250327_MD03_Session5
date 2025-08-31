package ra.session5_ex1234.service;

import ra.session5_ex1234.model.Student;

import java.util.List;

public interface StudentService {
    List<Student> findAll();

    Student findById(int id);

    boolean create(Student student);

    boolean update(Student student);

    boolean delete(int id);

    List<Student> FindAll (String search, String sort);
}
