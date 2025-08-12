package com.university.cs665.behavioural.strategy;

import com.university.cs665.common.Course;

import java.util.Map;

/**
 * Major GPA Calculation Strategy
 *
 * Design Pattern: Strategy Pattern
 * Role: Concrete Strategy
 *
 * Calculates GPA only for courses in the student's major
 */
public class MajorGPAStrategy implements GPACalculationStrategy {
    private String majorPrefix;

    public MajorGPAStrategy(String majorPrefix) {
        this.majorPrefix = majorPrefix.toUpperCase();
    }
    @Override
    public double calculateGPA(Map<Course, String> courseGrades) {
        if (courseGrades.isEmpty()) {
            return 0.0;
        }

        double totalPoints = 0.0;
        int totalCredits = 0;
        int majorCourses = 0;

        System.out.println("\n📊 Major GPA Calculation (Major: " + majorPrefix + "):");
        System.out.println("Course | Grade | Credits | Major? | Points");
        System.out.println("------------------------------------------");

        for (Map.Entry<Course, String> entry : courseGrades.entrySet()) {
            Course course = entry.getKey();
            String grade = entry.getValue();
            int credits = course.getCredits();
            boolean isMajorCourse = course.getCourseId().toUpperCase().startsWith(majorPrefix);

            if (shouldIncludeCourse(course, grade) && isMajorCourse) {
                double gradePoints = gradeToPoints(grade);
                double points = gradePoints * credits;

                totalPoints += points;
                totalCredits += credits;
                majorCourses++;

                System.out.printf("%s | %s | %d | ✓ | %.1f\n",
                        course.getCourseId(), grade, credits, points);
            } else {
                String majorStatus = isMajorCourse ? "✓" : "✗";
                System.out.printf("%s | %s | %d | %s | --\n",
                        course.getCourseId(), grade, credits, majorStatus);
            }
        }
        double gpa = totalCredits > 0 ? totalPoints / totalCredits : 0.0;

        System.out.println("------------------------------------------");
        System.out.printf("Major courses: %d (%d credits)\n", majorCourses, totalCredits);
        System.out.printf("Major GPA: %.2f\n", gpa);

        return gpa;
    }
    @Override
    public double gradeToPoints(String grade) {
        // Standard grade points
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
        // Include graded courses only
        return !grade.equalsIgnoreCase("W") &&
                !grade.equalsIgnoreCase("I") &&
                !grade.equalsIgnoreCase("P") &&
                !grade.equalsIgnoreCase("NP");
    }

    @Override
    public String getStrategyName() {
        return "Major GPA (" + majorPrefix + " courses only)";
    }

    @Override
    public String getDescription() {
        return "Calculates GPA using only courses in the " + majorPrefix + " major";
    }


}
