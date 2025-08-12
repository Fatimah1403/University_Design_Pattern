package com.university.cs665.structural.composite;

import com.university.cs665.common.faculty.FullTimeFaculty;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite class in Composite Pattern
 * Represents a Concentration that can contain courses and sub-concentrations
 *
 * Design Pattern: Composite Pattern
 * Role: Composite
 *
 * This class can contain both leaf nodes (courses) and other composite nodes
 * (sub-concentrations), forming a tree structure
 */
public class ConcentrationComposite implements AcademicComponent {
    private String name;
    private String description;
    private FullTimeFaculty coordinator;
    private List<AcademicComponent> components;

    public ConcentrationComposite(String name, String description) {
        this.name = name;
        this.description = description;
        this.components = new java.util.ArrayList<>();
    }

    @Override
    public void add(AcademicComponent component) {
        components.add(component);
        System.out.println("Added " + component.getName() + " to " + this.name);
    }

    @Override
    public void remove(AcademicComponent component) {
        components.remove(component);
        System.out.println("Removed " + component.getName() + " from " + this.name);
    }

    @Override
    public AcademicComponent getChild(int index) {
        return components.get(index);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String format() {
        StringBuilder html = new StringBuilder();
        html.append("<div class='concentration'>");
        html.append("<h3>").append(name).append("</h3>");
        html.append("<p>").append(description).append("</p>");

        if (coordinator != null) {
            html.append("<p><em>Coordinator: ").append(coordinator.getName()).append("</em></p>");
        }

        if (!components.isEmpty()) {
            html.append("<ul>");
            for (AcademicComponent component : components) {
                html.append(component.format());
            }
            html.append("</ul>");
        }

        html.append("<p><strong>Total: ").append(getCourseCount()).append(" courses, ");
        html.append(getTotalCredits()).append(" credits</strong></p>");
        html.append("</div>");

        return html.toString();
    }
    @Override
    public int getTotalCredits() {
        int totalCredits = 0;
        for (AcademicComponent component : components) {
            totalCredits += component.getTotalCredits();
        }
        return totalCredits;
    }
    @Override
    public int getCourseCount() {
        int courseCount = 0;
        for (AcademicComponent component : components) {
            courseCount += component.getCourseCount();
        }
        return courseCount;
    }
    @Override
    public void display(String indent) {
        System.out.println(indent + "📁 " + name + " (Concentration)");
        System.out.println(indent + "   " + description);
        System.out.println(indent + "   Contains: " + getCourseCount() +
                " courses, " + getTotalCredits() + " total credits");

        // Recursively display children with increased indentation
        for (AcademicComponent component : components) {
            component.display(indent + "   ");
        }
    }
    // Additional getters and setters
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public FullTimeFaculty getCoordinator() {
        return coordinator;
    }

    public void setCoordinator(FullTimeFaculty coordinator) {
        this.coordinator = coordinator;
        System.out.println(coordinator.getName() + " is now coordinating " + this.name);
    }

    public List<AcademicComponent> getComponents() {
        return new ArrayList<>(components); // Return copy to preserve encapsulation
    }
}


