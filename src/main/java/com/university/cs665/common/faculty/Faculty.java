package com.university.cs665.common.faculty;

import com.university.cs665.common.Course;
import com.university.cs665.common.Person;
import com.university.cs665.common.Student;

import java.util.ArrayList;
import java.util.List;

public abstract class Faculty extends Person {
    protected List<Course> teachingCourses;
    protected List<Student> advisingStudents;

    public Faculty(String name, String id, String email) {
        super(name, id, email);
        this.teachingCourses = new ArrayList<>();
        this.advisingStudents = new ArrayList<>();
    }

    public abstract int getMaxCourses();

    @Override
    public String getRole() {
        return "Faculty";
    }

    public boolean assignCourse(Course course) {
        if (teachingCourses.size() < getMaxCourses()) {
            teachingCourses.add(course);
            return true;
        } else {
            return false;
        }
    }

    public void addAdvisee(Student student) {
        advisingStudents.add(student);
        student.setAdvisor(this);
    }

    public List<Course> getTeachingCourses() { return teachingCourses; }
    public List<Student> getAdvisingStudents() { return advisingStudents; }

}






