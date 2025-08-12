package com.university.cs665.common.faculty;

/**
 * PartTimeFaculty class
 */
public class PartTimeFaculty extends Faculty {

    public PartTimeFaculty(String name, String id, String email) {
        super(name, id, email);
    }

    @Override
    public int getMaxCourses() {
        return 1;
    }

    @Override
    public String getRole() {
        return "Part-Time Faculty";
    }
}
