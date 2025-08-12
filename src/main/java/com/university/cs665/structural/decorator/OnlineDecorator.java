package com.university.cs665.structural.decorator;

/**
 * Concrete Decorator that makes a course available online
 *
 * Design Pattern: Decorator Pattern
 * Role: Concrete Decorator
 *
 * Adds online delivery, increases enrollment limit, adds tech fee
 */
public class OnlineDecorator extends CourseDecorator {
    private static final double TECH_FEE = 75.0;
    private static final double ENROLLMENT_MULTIPLIER = 2.0; // Double the limit
    private String platform;
    private String recordingSchedule;

    public OnlineDecorator(CourseComponent decoratedCourse, String platform) {
        super(decoratedCourse);
        this.platform = platform;
        this.recordingSchedule = "All sessions recorded";
    }

    @Override
    public String getDescription() {
        return decoratedCourse.getDescription() + " (Online)";
    }

    @Override
    public double getCost() {
        return decoratedCourse.getCost() + TECH_FEE;
    }

    @Override
    public int getEnrollmentLimit() {
        // Online courses can accommodate more students
        return (int)(decoratedCourse.getEnrollmentLimit() * ENROLLMENT_MULTIPLIER);
    }

    @Override
    public void display() {
        decoratedCourse.display();
        System.out.println("\n=== Online Delivery Added ===");
        System.out.println("Platform: " + platform);
        System.out.println("Recording: " + recordingSchedule);
        System.out.println("Technology Fee: $" + String.format("%.2f", TECH_FEE));
        System.out.println("Increased Enrollment Limit: " + getEnrollmentLimit());
        System.out.println("Total Cost: $" + String.format("%.2f", getCost()));
    }

    public String getPlatform() {
        return platform;
    }
}
