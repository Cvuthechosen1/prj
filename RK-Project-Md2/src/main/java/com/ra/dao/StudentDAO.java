package com.ra.dao;

import com.ra.model.entity.Student;
import java.util.List;
public interface StudentDAO {
    List<Student> getAll();
    Student getById(int id);
    boolean insert(Student student);
    boolean update(Student student);
    boolean delete(int id);

    Student login(String identifier, String password);
    boolean changePassword(int studentId, String newPassword);
    boolean registerCourse(int studentId, int courseId);
    boolean isCourseRegistered(int studentId, int courseId);
    boolean cancelCourse(int studentId, int courseId);
}
