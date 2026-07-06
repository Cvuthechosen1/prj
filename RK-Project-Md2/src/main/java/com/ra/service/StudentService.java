package com.ra.service;

import com.ra.model.entity.Course;
import com.ra.model.entity.Student;
import java.util.List;

public interface StudentService {

    static List<Student> getStudents() {
        return null;
    }

    Student loginAdmin(String emailOrPhone, String password);
    Student loginStudent(String emailOrPhone, String password);

    boolean updatePassword(int studentId, String oldPassword, String newPassword);

    boolean registerCourse(int studentId, int courseId);
    boolean cancelEnrollment(int studentId, int courseId);

    List<Course> getEnrolledCourses(int studentId);
    List<Course> sortEnrolledCourses(int studentId, String sortBy, boolean ascending);
    List<Course> searchEnrolledCourseByName(int studentId, String keyword);
}