package ra.session5_ex1234.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session5_ex1234.model.Student;
import ra.session5_ex1234.repository.StudentRepository;
import ra.session5_ex1234.service.StudentService;

import java.util.List;
@Service
public class StudentServiceImp implements StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student findById(int id) {
        return studentRepository.findById(id);
    }

    @Override
    public boolean create(Student student) {
        return studentRepository.create(student);
    }

    @Override
    public boolean update(Student student) {
        return studentRepository.update(student);
    }

    @Override
    public boolean delete(int id) {
        return studentRepository.delete(id);
    }

    @Override
    public List<Student> FindAll(String search, String sort) {
        return studentRepository.FindAll(search, sort);
    }

}
