package com.university.cs665.structural.decorator;

import com.university.cs665.common.Course;
import com.university.cs665.common.Student;
import com.university.cs665.common.faculty.Faculty;

/**
 * Concrete Component in Decorator Pattern
 * Represents a basic course without any additional features
 *
 * Design Pattern: Decorator Pattern
 * Role: Concrete Component
 *
 * This is the base course that will be wrapped by decorators
 */
public class BasicCourse implements CourseComponent {
    private String courseId;
    private String name;
    private String description;
    private double baseCost;
    private int credits;
    private int enrollmentLimit;
    private Faculty instructor;
    private String prerequisites;

    public BasicCourse(String courseId, String name, double baseCost,
                       int credits, int enrollmentLimit) {
        this.courseId = courseId;
        this.name = name;
        this.baseCost = baseCost;
        this.credits = credits;
        this.enrollmentLimit = enrollmentLimit;
        this.description = name;  // Basic description is just the name
        this.prerequisites = "None";
    }
    @Override
    public String getCourseId() { return courseId; }
    @Override
    public String getName() { return name; }
    @Override
    public String getDescription() { return description; }
    @Override
    public double getCost() {
        return baseCost;
    }
    @Override
    public int getCredits() { return credits; }
    @Override
    public int getEnrollmentLimit() { return enrollmentLimit; }
    @Override
    public Faculty getInstructor() { return instructor; }

    public void setInstructor(Faculty instructor) {
        this.instructor = instructor;
    }
    @Override
    public void display() {
        System.out.println("\n========== Course Details ==========");
        System.out.println("Course: " + courseId + " - " + name);
        System.out.println("Description: " + description);
        System.out.println("Credits: " + credits);
        System.out.println("Cost: $" + String.format("%.2f", baseCost));
        System.out.println("Enrollment Limit: " + enrollmentLimit);
        System.out.println("Prerequisites: " + prerequisites);
        if (instructor != null) {
            System.out.println("Instructor: " + instructor.getName());
        }
        System.out.println("===================================");
    }
    @Override
    public String getPrerequisites() {
        return prerequisites;
    }

    public void setPrerequisites(String prerequisites) {
        this.prerequisites = prerequisites;
    }

    @Override
    public boolean canEnroll(Student student) {
        // Basic course has no special requirements
        return true;
    }

}
