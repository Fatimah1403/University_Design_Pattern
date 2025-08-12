package com.university.cs665.structural.decorator;

import com.university.cs665.common.Student;

/**
 * Concrete Decorator that creates an honors section
 *
 * Design Pattern: Decorator Pattern
 * Role: Concrete Decorator
 *
 * Add honors designation, GPA requirement, smaller class size
 */
public class HonorsDecorator extends CourseDecorator {
    private static final double HONORS_FEE = 200.0;
    private static final double GPA_REQUIREMENT = 3.5;
    private static final double ENROLLMENT_REDUCTION = 0.5; // Half the size
    private String additionalProject;

    public HonorsDecorator(CourseComponent decoratedCourse, String additionalProject) {
        super(decoratedCourse);
        this.additionalProject = additionalProject;
    }

    @Override
    public String getDescription() {
        return decoratedCourse.getDescription() + " - Honors Section";
    }

    @Override
    public double getCost() {
        return decoratedCourse.getCost() + HONORS_FEE;
    }

    @Override
    public int getEnrollmentLimit() {
        // Honors sections are smaller
        return Math.max(10, (int)(decoratedCourse.getEnrollmentLimit() * ENROLLMENT_REDUCTION));
    }

    @Override
    public String getPrerequisites() {
        return decoratedCourse.getPrerequisites() +
                ", Minimum GPA: " + GPA_REQUIREMENT;
    }

    @Override
    public boolean canEnroll(Student student) {
        // Check base requirements first
        if (!decoratedCourse.canEnroll(student)) {
            return false;
        }

        // Check GPA requirement (simplified - in real system would calculate)
        // For demo, we'll simulate this
        double studentGPA = 3.7; // Simulated GPA
        if (studentGPA < GPA_REQUIREMENT) {
            System.out.println("Student does not meet GPA requirement of " + GPA_REQUIREMENT);
            return false;
        }

        return true;
    }

    @Override
    public void display() {
        decoratedCourse.display();
        System.out.println("\n=== Honors Section Added ===");
        System.out.println("GPA Requirement: " + GPA_REQUIREMENT);
        System.out.println("Additional Project: " + additionalProject);
        System.out.println("Honors Fee: $" + String.format("%.2f", HONORS_FEE));
        System.out.println("Reduced Enrollment Limit: " + getEnrollmentLimit());
        System.out.println("Total Cost: $" + String.format("%.2f", getCost()));
        System.out.println("Prerequisites: " + getPrerequisites());
    }

    public String getAdditionalProject() {
        return additionalProject;
    }
}
