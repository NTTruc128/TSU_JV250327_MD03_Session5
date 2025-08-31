package ra.session5_ex1234.repository.imp;

import org.springframework.stereotype.Repository;
import ra.session5_ex1234.model.Student;
import ra.session5_ex1234.repository.StudentRepository;
import ra.session5_ex1234.util.ConnectionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepositoryImp implements StudentRepository {
    @Override
    public List<Student> findAll() {
        Connection conn = null;
        CallableStatement callSt = null;
        List<Student> listStudents = null;

        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call find_all_student()}");
            ResultSet rs = callSt.executeQuery();
            listStudents = new ArrayList<Student>();
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("student_id"));
                student.setStudentName(rs.getString("student_name"));
                student.setEmail(rs.getString("student_email"));
                student.setBirthday(rs.getDate("student_dob").toLocalDate());
                student.setAvgMark(rs.getFloat("student_avg"));
                listStudents.add(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return listStudents;
    }

    @Override
    public Student findById(int id) {
        Connection conn = null;
        CallableStatement callSt = null;
        Student student = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call find_student_by_id(?)}");
            callSt.setInt(1, id);
            ResultSet rs = callSt.executeQuery();
            if (rs.next()) {
                student = new Student();
                student.setId(rs.getInt("student_id"));
                student.setStudentName(rs.getString("student_name"));
                student.setEmail(rs.getString("student_email"));
                student.setBirthday(rs.getDate("student_dob").toLocalDate());
                student.setAvgMark(rs.getFloat("student_avg"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return student;
    }

    public boolean create(Student student) {
        Connection conn = null;
        CallableStatement callSt = null;
        boolean result = false;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call create_student(?,?,?,?)}");
            callSt.setString(1, student.getStudentName());
            callSt.setString(2, student.getEmail());
            callSt.setDate(3, Date.valueOf(student.getBirthday()));
            callSt.setFloat(4, student.getAvgMark());
            callSt.executeUpdate();
            result = true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return result;
    }

    @Override
    public boolean update(Student student) {
        Connection conn = null;
        CallableStatement callSt = null;
        boolean result = false;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call update_student(?,?,?,?,?)}");
            callSt.setInt(1, student.getId());
            callSt.setString(2, student.getStudentName());
            callSt.setString(3, student.getEmail());
            callSt.setDate(4, Date.valueOf(student.getBirthday()));
            callSt.setFloat(5, student.getAvgMark());
            callSt.executeUpdate();
            result = true;
            } catch (SQLException e) {
              e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return result;
    }

    @Override
    public boolean delete(int id) {
        Connection conn = null;
        CallableStatement callSt = null;
        boolean result = false;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call delete_student(?)}");
            callSt.setInt(1, id);
            callSt.executeUpdate();
            result = true;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return result;
    }

    @Override
    public List<Student> FindAll(String search, String sort) {
        Connection conn = null;
        CallableStatement callSt = null;
        List<Student> listStudents = null;

        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call FindAllStudent(?,?)}");
            callSt.setString(1, search);
            callSt.setString(2, sort);
            List<Student> students = new ArrayList<Student>();
            ResultSet rs = callSt.executeQuery();
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("student_id"));
                student.setStudentName(rs.getString("student_name"));
                student.setEmail(rs.getString("student_email"));
                student.setBirthday(rs.getDate("student_dob").toLocalDate());
                student.setAvgMark(rs.getFloat("student_avg"));
                students.add(student);
            }
            return students;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return null ;
    }
}
