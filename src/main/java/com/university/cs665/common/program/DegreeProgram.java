package com.university.cs665.common.program;

import com.university.cs665.common.Course;

import java.util.ArrayList;
import java.util.List;

/**
 * DegreeProgram class
 */
public class DegreeProgram extends Program {
    private List<Course> coreCourses;
    private List<Course> electiveCourses;
    private int duration; // in years
    private boolean requiresThesis;

    public DegreeProgram(String name, String type, int duration) {
        super(name, type);
        this.duration = duration;
        this.coreCourses = new ArrayList<>();
        this.electiveCourses = new ArrayList<>();
        this.requiresThesis = type.equals("MS");
    }

    @Override
    public String getRequirements() {
        return String.format("%s Program: %d years, %d core courses, %d electives%s",
                type, duration, coreCourses.size(), electiveCourses.size(), requiresThesis ? ", Thesis required" : "");

    }
    public boolean isLastYear(int currentYear) {
        return currentYear == duration;
    }

    public boolean isLastSemester(int currentYear, int currentSemester) {
        return isLastYear(currentYear) && currentSemester == 2;
    }
}