package com.university.cs665.common.program;

import com.university.cs665.common.Course;

import java.util.ArrayList;
import java.util.List;

public abstract class Program {
    protected String name;
    protected String type;
    protected List<Course> requiredCourses;

    public Program(String name, String type) {
        this.name = name;
        this.type = type;
        this.requiredCourses = new ArrayList<>();
    }

    public abstract String getRequirements();

    public String getName() { return name; }
    public String getType() { return type; }

    @Override
    public String toString() {
        return type + " in " + name;
    }

}





