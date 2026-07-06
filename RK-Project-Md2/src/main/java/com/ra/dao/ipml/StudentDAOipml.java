package com.ra.dao.ipml;

import com.ra.config.DBConnection;
import com.ra.dao.StudentDAO;
import com.ra.model.entity.Student;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOipml implements StudentDAO {
    @Override
    public List<Student> getAll() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        List<Student> students = new ArrayList<>();

        try {
            conn = DBConnection.getConnection();
            stmt = conn.createStatement();
            String sql = "select * from student";
            rs = stmt.executeQuery(sql);

            while (rs.next()){
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));

                if (rs.getDate("dob") != null) {
                    student.setDob(rs.getDate("dob").toLocalDate());
                }

                student.setEmail(rs.getString("email"));
                student.setSex(rs.getBoolean("sex"));
                student.setPhone(rs.getString("phone"));
                student.setRole(rs.getString("role"));
                student.setPassword(rs.getString("password"));
                if (rs.getTimestamp("created_at") != null) {
                    student.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime().toLocalDate());
                }
                students.add(student);
            }
        }catch (SQLException e){
            throw  new RuntimeException(e);
        } finally {
            DBConnection.   closeConnection(conn);
        }
        rs = null;
        return students;
    }

    @Override
    public Student getById(int id) {
        return null;
    }

    @Override
    public boolean insert(Student student) {
        return false;
    }

    @Override
    public boolean update(Student student) {
        return false;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }

    @Override
    public Student login(String identifier, String password) {
        return null;
    }

    @Override
    public boolean changePassword(int studentId, String newPassword) {
        return false;
    }

    @Override
    public boolean registerCourse(int studentId, int courseId) {
        return false;
    }

    @Override
    public boolean isCourseRegistered(int studentId, int courseId) {
        return false;
    }

    @Override
    public boolean cancelCourse(int studentId, int courseId) {
        return false;
    }
}
