package com.university.cs665.structural.composite;

import com.university.cs665.common.Course;

/**
 * Leaf class in Composite Pattern
 * Represents a Course in the academic hierarchy
 *
 * Design Pattern: Composite Pattern
 * Role: Leaf
 *
 * This is the leaf node - it has no children and represents
 * the actual courses in our concentration hierarchy
 */

public class CourseLeaf implements AcademicComponent {
    private Course course;
    public CourseLeaf(Course course) {
        this.course = course;
    }
    @Override
    public String getName() {
        return course.getCourseId() + " - " + course.getName();
    }

    @Override
    public String format() {
        StringBuilder html = new StringBuilder();
        html.append("<li class='course'>");
        html.append("<strong>").append(course.getCourseId()).append("</strong>: ");
        html.append(course.getName());
        html.append(" (").append(course.getCredits()).append(" credits)");
        if (course.getInstructor() != null) {
            html.append(" - Instructor: ").append(course.getInstructor().getName());
        }
        html.append("</li>");
        return html.toString();
    }
    @Override
    public int getTotalCredits() {
        return course.getCredits();
    }
    @Override
    public int getCourseCount() {
        return 1; // A course is a single course
    }
    @Override
    public void display(String indent) {
        System.out.println(indent + "📄 " + getName() +
                " (" + course.getCredits() + " credits)");

    }
    // Leaf nodes don't support add/remove/getChild operations
    // They will use the default implementations that throw exceptions

    /**
     * Get the underlying course object
     */
    public Course getCourse() {
        return course;
    }
}
