package com.university.cs665.common;

import com.university.cs665.common.faculty.FullTimeFaculty;

import java.util.ArrayList;
import java.util.List;

/**
 * Concentration class (for course organization)
 */
public class Concentration {
    private String name;
    private String description;
    private FullTimeFaculty coordinator;
    private List<Course> courses;
    private List<Concentration> subConcentrations;

    public Concentration(String name, String description) {
        this.name = name;
        this.description = description;
        this.courses = new ArrayList<>();
        this.subConcentrations = new ArrayList<>();
    }
    public void addCourse(Course course) {
        courses.add(course);
    }
    public void addSubConcentration(Concentration concentration) {
        subConcentrations.add(concentration);
    }

    public String format() {
        StringBuilder html = new StringBuilder();
        html.append("<html><h2>").append(name).append("</h2>");
        html.append("<p>").append(description).append("</p>");

        if (!subConcentrations.isEmpty()) {
            html.append("<h3>Sub-concentrations:</h3><ul>");
            for (Concentration sub : subConcentrations) {
                html.append("<li>").append(sub.getName()).append("</li>");
            }
            html.append("</ul>");
        }
        if (!courses.isEmpty()) {
            html.append("<h3>Courses:</h3><ul>");
            for (Course course : courses) {
                html.append("<li>").append(course.getCourseId()).append("</li>");
            }
            html.append("</ul>");
        }
        html.append("</html>");
        return html.toString();
    }

    // Getters and setters
    public String getName() { return name; }
    public String getDescription() { return description; }
    public FullTimeFaculty getCoordinator() { return coordinator; }
    public void setCoordinator(FullTimeFaculty coordinator) { this.coordinator = coordinator; }
    public List<Course> getCourses() { return courses; }
    public List<Concentration> getSubConcentrations() { return subConcentrations; }
}
