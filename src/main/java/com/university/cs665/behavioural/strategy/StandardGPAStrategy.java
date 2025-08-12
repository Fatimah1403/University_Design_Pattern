package com.university.cs665.behavioural.strategy;

import com.university.cs665.common.Course;

import java.util.Map;

/**
 * Standard GPA Calculation Strategy
 *
 * Design Pattern: Strategy Pattern
 * Role: Concrete Strategy
 *
 * Implements standard 4.0 scale GPA calculation
 * A=4.0, B=3.0, C=2.0, D=1.0, F=0.0
 */
public class StandardGPAStrategy implements GPACalculationStrategy {

    @Override
    public double calculateGPA(Map<Course, String> courseGrades) {
        if (courseGrades.isEmpty()) {
            return 0.0;
        }
        double totalPoints = 0.0;
        int totalCredits = 0;

        System.out.println("\n📊 Standard GPA Calculation:");
        System.out.println("Course | Grade | Credits | Points");
        System.out.println("--------------------------------");

        for (Map.Entry<Course, String> entry : courseGrades.entrySet()) {
            Course course = entry.getKey();
            String grade = entry.getValue();

            if (shouldIncludeCourse(course, grade)) {
                double gradePoints = gradeToPoints(grade);
                int credits = course.getCredits();
                double points = gradePoints * credits;

                totalPoints += points;
                totalCredits += credits;

                System.out.printf("%s | %s | %d | %.1f\n",
                        course.getCourseId(), grade, credits, points);
            }
        }
        double gpa = totalCredits > 0 ? totalPoints / totalCredits : 0.0;

        System.out.println("--------------------------------");
        System.out.printf("Total: %d credits, %.1f points\n", totalCredits, totalPoints);
        System.out.printf("GPA: %.2f\n", gpa);

        return gpa;
    }

    @Override
    public double gradeToPoints(String grade) {
        switch (grade.toUpperCase()) {
            case "A":
            case "A+": return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B":  return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C":  return 2.0;
            case "C-": return 1.7;
            case "D+": return 1.3;
            case "D":  return 1.0;
            case "D-": return 0.7;
            case "F":  return 0.0;
            default:   return 0.0;
        }
    }
    @Override
    public boolean shouldIncludeCourse(Course course, String grade) {
        // Include all graded courses
        return !grade.equalsIgnoreCase("W") && // Not withdrawn
                !grade.equalsIgnoreCase("I") && // Not incomplete
                !grade.equalsIgnoreCase("P") && // Not pass (in pass/fail)
                !grade.equalsIgnoreCase("NP");  // Not no-pass
    }
    @Override
    public String getStrategyName() {
        return "Standard GPA (4.0 Scale)";
    }

    @Override
    public String getDescription() {
        return "Traditional 4.0 scale: A=4.0, B=3.0, C=2.0, D=1.0, F=0.0";
    }

}
