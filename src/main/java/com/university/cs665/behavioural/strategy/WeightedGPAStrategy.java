package com.university.cs665.behavioural.strategy;

import com.university.cs665.common.Course;

import java.util.Map;

public class WeightedGPAStrategy implements GPACalculationStrategy {
    @Override
     public double calculateGPA(Map<Course, String> courseGrades) {
        if (courseGrades.isEmpty()) {
            return 0.0;
        }
        double totalPoints = 0.0;
        int totalCredits = 0;

        System.out.println("\n📊 Weighted GPA Calculation:");
        System.out.println("Course | Grade | Level | Credits | Base | Weight | Total");
        System.out.println("-------------------------------------------------------");

        for (Map.Entry<Course, String> entry : courseGrades.entrySet()) {
            Course course = entry.getKey();
            String grade = entry.getValue();

            if (shouldIncludeCourse(course, grade)) {
                double basePoints = gradeToPoints(grade);
                double weight = getWeight(course);
                double weightedPoints = Math.min(5.0, basePoints + weight);
                int credits = course.getCredits();
                double totalCoursePoints = weightedPoints * credits;

                totalPoints += totalCoursePoints;
                totalCredits += credits;

                String level = isHonorsOrGrad(course) ? "H/G" : "Reg";
                System.out.printf("%s | %s | %s | %d | %.1f | +%.1f | %.1f\n",
                        course.getCourseId(), grade, level, credits,
                        basePoints, weight, totalCoursePoints);

            }

        }
        double gpa = totalCredits > 0 ? totalPoints / totalCredits : 0.0;

        System.out.println("-------------------------------------------------------");
        System.out.printf("Total: %d credits, %.1f weighted points\n", totalCredits, totalPoints);
        System.out.printf("Weighted GPA: %.2f\n", gpa);

        return gpa;
    }
    @Override
    public double gradeToPoints(String grade) {
        // Same as standard strategy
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
    private double getWeight(Course course) {
        if (isHonorsOrGrad(course)) {
            return 0.5; // Add 0.5 points for honors/grad courses
        }
        return 0.0;
    }

    private boolean isHonorsOrGrad(Course course) {
        // Check if course is honors or graduate level
        String courseId = course.getCourseId().toUpperCase();
        String courseName = course.getName().toUpperCase();

        return courseId.contains("H") ||     // Honors designation
                courseId.startsWith("5") ||   // 500-level (graduate)
                courseId.startsWith("6") ||   // 600-level (graduate)
                courseName.contains("HONORS") ||
                courseName.contains("ADVANCED") ||
                course.getLevel().equalsIgnoreCase("Graduate");
    }

    @Override
    public boolean shouldIncludeCourse(Course course, String grade) {
        // Include all graded courses
        return !grade.equalsIgnoreCase("W") &&
                !grade.equalsIgnoreCase("I") &&
                !grade.equalsIgnoreCase("P") &&
                !grade.equalsIgnoreCase("NP");
    }

    @Override
    public String getStrategyName() {
        return "Weighted GPA (5.0 Scale)";
    }

    @Override
    public String getDescription() {
        return "Honors/Graduate courses receive +0.5 weight (max 5.0)";
    }
}
