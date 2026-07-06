package com.ra.model.entity;

import java.time.LocalDate;

public class Course {
    private int id;
    private String courseName;
    private int duration;
    private String instructorName;
    private LocalDate createdAt;
    public Course(){

    }
    public Course(int id, String courseName, int duration, String instructorName, LocalDate createdAt) {
        this.id = id;
        this.courseName = courseName;
        this.duration = duration;
        this.instructorName = instructorName;
        this.createdAt = createdAt;
    }
    public int getId() {
        return this.id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCourseName() {
        return this.courseName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public int getDuration() {
        return this.duration;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }
    public String getInstructorName() {
        return this.instructorName;
    }
    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }
    public LocalDate getCreatedAt() {
        return this.createdAt;
    }
    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public String toString(){
        return "Mã khóa học: " + this.id +
                ", Tên khóa học: '" + this.courseName + '\'' +
                ", Thời lượng: " + this.duration + " tháng" +
                ", Giảng viên: '" + this.instructorName + '\'' +
                ", Ngày tạo: " + this.createdAt;
    }
}
