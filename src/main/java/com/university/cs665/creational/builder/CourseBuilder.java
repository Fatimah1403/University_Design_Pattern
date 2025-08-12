package com.university.cs665.creational.builder;


import com.university.cs665.common.Course;
import com.university.cs665.common.faculty.Faculty;

import java.util.ArrayList;
import java.util.List;

/**
 * Builder pattern Implementation for course Creation
 * Design Pattern: Builder Pattern
 * Purpose: Encapsulate object creation and provide a single point for creating
 * different types of courses in the university system
 * Benefits:
 *  1. Handles multiple optional parameters elegantly
 *  2. Makes code more readable and maintainable
 *   3. Ensures courses are created in a valid state
 *  4. Allows different representations of courses
 */
public class CourseBuilder {
    // Required parameters
    private String courseId;
    private String name;
    private int enrollmentLimit;

    // Optional parameters with default values
    private String description = "No description available";
    private String syllabus = "Syllabus to be provided";
    private int credits = 4;
    private Faculty instructor = null;
    private List<String> prerequisites = new ArrayList<>();
    private String department = "Computer Science";
    private String level = "Undergraduate";
    private boolean hasLab = false;
    private boolean isOnline = false;

    /**
     * Constructor - can be empty or with required fields
     */
    public CourseBuilder() {
        // Empty constructor for maximum flexibility
    }

    /**
     * Alternative constructor with required fields
     */
    public CourseBuilder(String courseId, String name, int enrollmentLimit) {
        this.courseId = courseId;
        this.name = name;
        this.enrollmentLimit = enrollmentLimit;
    }

    // Builder methods - return 'this' for method chaining

    public CourseBuilder setCourseId(String courseId) {
        this.courseId = courseId;
        System.out.println("Builder:  SettingCourse ID  to " + courseId);
        return this;
    }

    public CourseBuilder setName(String name) {
        this.name = name;
        System.out.println("Builder:  Setting Name to " + name);
        return this;
    }
    public CourseBuilder setEnrollmentLimit(int enrollmentLimit) {
        this.enrollmentLimit = enrollmentLimit;
        System.out.println("Builder:  Setting Enrollment Limit to " + enrollmentLimit);
        return this;
    }
    public CourseBuilder setDescription(String description) {
        this.description = description;
        System.out.println("Builder:  Adding description");
        return this;
    }
    public CourseBuilder setSyllabus(String syllabus) {
        this.syllabus = syllabus;
        System.out.println("Builder:  Adding syllabus");
        return this;
    }
    public CourseBuilder setCredits(int credits) {
        this.credits = credits;
        System.out.println("Builder:  Adding credits");
        return this;
    }
    public CourseBuilder setInstructor(Faculty instructor) {
        this.instructor = instructor;
        System.out.println("Builder:  Assigning instructor");
        return this;
    }
    public CourseBuilder addPrerequisite(String prerequisite) {
        this.prerequisites.add(prerequisite);
        System.out.println("Builder:  Adding prerequisite");
        return this;
    }
    public CourseBuilder setDepartment(String department) {
        this.department = department;
        return this;
    }
    public CourseBuilder setLevel(String level) {
        this.level = level;
        System.out.println("Builder:  Setting level");
        return this;
    }
    public CourseBuilder setHasLab(boolean hasLab) {
        this.hasLab = hasLab;
        if (hasLab) {
            System.out.println("Builder:  Course includes lab component");
        }
        return this;
    }
    public CourseBuilder setIsOnline(boolean isOnline) {
        this.isOnline = isOnline;
        if (isOnline) {
            System.out.println("Builder:  Course is online");
        }
        return this;
    }

    /**
     * Build method - creates the final course object
     * validates that all required fields are set
     *
     */
    public Course build() {
        if (courseId == null || courseId.isEmpty() ) {
            throw new IllegalStateException("Course ID is required!");
        }
        if (name == null || name.isEmpty()) {
            throw new IllegalStateException("Course name is required!");
        }
        if (enrollmentLimit <= 0) {
            throw new IllegalStateException("Enrollment limit must be positive");
        }
        System.out.println("Builder: Building course " + courseId + "...");

        // Create the course object
        Course course = new Course(courseId, name, enrollmentLimit);

        // Set optional parameters

        course.setDescription(description);
        course.setSyllabus(syllabus);
        course.setCredits(credits);

        if (instructor != null) {
            course.setInstructor(instructor);
        }

        // Set additional properties (these would be in an enhanced Course class)
        course.setDepartment(department);
        course.setLevel(level);
        course.setHasLab(hasLab);
        course.setIsOnline(isOnline);

        for (String prereq : prerequisites) {
            course.addPrerequisite(prereq);
        }
        System.out.println("Builder: Course " + courseId + " built successfully!");
        return course;
    }
    /**
     * Reset method - clears the builder for reuse
     */
    public CourseBuilder reset() {
        this.courseId = null;
        this.name = null;
        this.enrollmentLimit = 0;
        this.description = "No description available";
        this.syllabus = "Syllabus to be provided";
        this.credits = 4;
        this.instructor = null;
        this.prerequisites = new ArrayList<>();
        this.department = null;
        this.level = null;
        this.hasLab = false;
        this.isOnline = false;
        System.out.println("Builder: Reset for new course");

        return this;
    }

}
