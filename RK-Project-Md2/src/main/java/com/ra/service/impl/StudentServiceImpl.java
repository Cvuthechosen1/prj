package com.ra.service.impl;

import com.ra.config.DBConnection;
import com.ra.dao.StudentDAO;
import com.ra.dao.ipml.StudentDAOipml;
import com.ra.model.entity.Course;
import com.ra.model.entity.Student;
import com.ra.service.StudentService;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl implements StudentService {
    private final StudentDAO studentDAO = new StudentDAOipml();

    @Override
    public Student loginAdmin(String emailOrPhone, String password) {
        return studentDAO.login(emailOrPhone, password);
    }

    @Override
    public Student loginStudent(String emailOrPhone, String password) {
        return null;
    }

    @Override
    public boolean updatePassword(int studentId, String oldPassword, String newPassword) {
        return false;
    }

    @Override
    public boolean registerCourse(int studentId, int courseId) {
        return false;
    }

    @Override
    public boolean cancelEnrollment(int studentId, int courseId) {
        return false;
    }

    @Override
    public List<Course> getEnrolledCourses(int studentId) {
        return List.of();
    }

    @Override
    public List<Course> sortEnrolledCourses(int studentId, String sortBy, boolean ascending) {
        return List.of();
    }

    @Override
    public List<Course> searchEnrolledCourseByName(int studentId, String keyword) {
        return List.of();
    }

    public void validate(){

    }
}
