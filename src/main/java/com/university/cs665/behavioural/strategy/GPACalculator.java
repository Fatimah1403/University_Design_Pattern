package com.university.cs665.behavioural.strategy;

import com.university.cs665.common.Course;
import com.university.cs665.common.Student;

import java.util.HashMap;
import java.util.Map;

/**
 * Context class for Strategy Pattern
 * Manages GPA calculation using different strategies
 *
 * Design Pattern: Strategy Pattern
 * Role: Context
 */
public class GPACalculator {
    private GPACalculationStrategy strategy;
    private Student student;

    public GPACalculator(Student student) {
        this.student = student;
        this.strategy = new StandardGPAStrategy();
    }


    /**
     * Set the GPA calculation strategy
     * @param strategy The strategy to use
     */
    public void setStrategy(GPACalculationStrategy strategy) {
        this.strategy = strategy;
        System.out.println("\n🔄 Switched to: " + strategy.getStrategyName());
        System.out.println("   " + strategy.getDescription());
    }

    /**
     * Calculate GPA using current strategy
     * @return calculated GPA
     */
    public double calculateGPA() {
        Map<Course, String> courseGrades = student.getCompletedCourses();
        if (courseGrades.isEmpty()) {
            System.out.println("No completed courses found for " + student.getName());
            return 0.0;
        }

        System.out.println("\nCalculating GPA for: " + student.getName());
        return strategy.calculateGPA(courseGrades);
    }
    /**
     * Calculate GPA with a specific set of courses (for testing)
     * @param courseGrades Map of courses to grades
     * @return calculated GPA
     */
    public double calculateGPA(Map<Course, String> courseGrades) {
        System.out.println("\nCalculating GPA for: " + student.getName());
        return strategy.calculateGPA(courseGrades);
    }

    /**
     * Compare different GPA calculations
     * @param courseGrades Courses and grades to calculate
     */
    public void compareAllStrategies(Map<Course, String> courseGrades) {
        System.out.println("\n============================================");
        System.out.println("GPA COMPARISON FOR: " + student.getName());
        System.out.println("============================================");

        // Store original strategy
        GPACalculationStrategy originalStrategy = this.strategy;

        // Test all strategies
        GPACalculationStrategy[] strategies = {
                new StandardGPAStrategy(),
                new WeightedGPAStrategy(),
                new PassFailGPAStrategy(),
                new MajorGPAStrategy("CS")
        };

        Map<String, Double> results = new HashMap<>();

        for (GPACalculationStrategy strat : strategies) {
            setStrategy(strat);
            double gpa = calculateGPA(courseGrades);
            results.put(strat.getStrategyName(), gpa);
        }

        // Summary
        System.out.println("\n============================================");
        System.out.println("GPA SUMMARY:");
        System.out.println("============================================");
        for (Map.Entry<String, Double> entry : results.entrySet()) {
            System.out.printf("%-30s: %.2f\n", entry.getKey(), entry.getValue());
        }

        // Find highest and lowest
        double highest = results.values().stream().max(Double::compareTo).orElse(0.0);
        double lowest = results.values().stream().min(Double::compareTo).orElse(0.0);

        System.out.println("\nHighest GPA: " + String.format("%.2f", highest));
        System.out.println("Lowest GPA: " + String.format("%.2f", lowest));
        System.out.println("Difference: " + String.format("%.2f", highest - lowest));

        // Restore original strategy
        setStrategy(originalStrategy);
    }

    /**
     * Get current strategy
     */
    public GPACalculationStrategy getStrategy() {
        return strategy;
    }

    /**
     * Get student
     */
    public Student getStudent() {
        return student;
    }

}

