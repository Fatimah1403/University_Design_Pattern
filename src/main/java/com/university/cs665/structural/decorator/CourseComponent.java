package com.university.cs665.structural.decorator;


import com.university.cs665.common.Student;
import com.university.cs665.common.faculty.Faculty;

/**
 * Component Interface for Decorator Pattern
 *
 * Design Pattern: Decorator Pattern
 * Role: Component
 *
 * This interface defines the common operations for both basic courses
 * and decorated courses in the university system.
 */
public interface CourseComponent {
    String getCourseId();
    String getName();
    String getDescription();
    double getCost();
    int getCredits();
    int getEnrollmentLimit();

    /**
     * Get the instructor
     */
    Faculty getInstructor();

    /**
     * Display course details
     */
    void display();

    /**
     * Get prerequisites (might have additional prereqs for honors)
     */
    String getPrerequisites();

    /**
     * Check if student meets requirements
     */
    boolean canEnroll(Student student);
}
