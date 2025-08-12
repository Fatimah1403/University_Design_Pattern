package com.university.cs665.structural.decorator;

/**
 * Concrete Decorator that adds lab component to a course
 *
 * Design Pattern: Decorator Pattern
 * Role: Concrete Decorator
 *
 * Adds lab sessions, extra credit, and additional cost
 */
public class LabDecorator extends CourseDecorator {

    private static final double LAB_FEE = 150.0;
    private static final int EXTRA_CREDIT = 1;
    private String labSchedule;

    public LabDecorator(CourseComponent decoratedCourse, String labSchedule) {
        super(decoratedCourse);
        this.labSchedule = labSchedule;
    }

    @Override
    public double getCost() {
        return decoratedCourse.getCost() + LAB_FEE;
    }

    @Override
    public int getCredits() {
        return decoratedCourse.getCredits() + EXTRA_CREDIT;
    }

    @Override
    public void display() {
        decoratedCourse.display();
        System.out.println("\n=== Lab Component Added ===");
        System.out.println("Lab Schedule: " + labSchedule);
        System.out.println("Lab Fee: $" + String.format("%.2f", LAB_FEE));
        System.out.println("Additional Credit: +" + EXTRA_CREDIT);
        System.out.println("Total Credits: " + getCredits());
        System.out.println("Total Cost: $" + String.format("%.2f", getCost()));
    }
}
