package com.university.cs665.behavioural.strategy;

import com.university.cs665.common.Course;

import java.util.Map;

/**
 * Pass/Fail GPA Calculation Strategy
 *
 * Design Pattern: Strategy Pattern
 * Role: Concrete Strategy
 *
 * Only includes courses with letter grades (excludes P/NP courses)
 * Used for students who take some courses pass/fail
 */
public class PassFailGPAStrategy implements GPACalculationStrategy {
    @Override
    public double calculateGPA(Map<Course, String> courseGrades) {
        if (courseGrades.isEmpty()) {
            return 0.0;
        }
        double totalPoints = 0.0;
        int totalCredits = 0;
        int passFailCourses = 0;

        System.out.println("\n📊 Pass/Fail Adjusted GPA Calculation:");
        System.out.println("Course | Grade | Credits | Included | Points");
        System.out.println("--------------------------------------------");

        for (Map.Entry<Course, String> entry : courseGrades.entrySet()) {
            Course course = entry.getKey();
            String grade = entry.getValue();
            int credits = course.getCredits();

            if (shouldIncludeCourse(course, grade)) {
                double gradePoints = gradeToPoints(grade);
                double points = gradePoints * credits;

                totalPoints += points;
                totalCredits += credits;

                System.out.printf("%s | %s | %d | ✓ | %.1f\n",
                        course.getCourseId(), grade, credits, points);
            } else {
                passFailCourses++;
                String status = grade.equals("P") ? "Pass" :
                        grade.equals("NP") ? "No Pass" : grade;
                System.out.printf("%s | %s | %d | ✗ | --\n",
                        course.getCourseId(), status, credits);
            }
        }

        double gpa = totalCredits > 0 ? totalPoints / totalCredits : 0.0;

        System.out.println("--------------------------------------------");
        System.out.printf("Graded courses: %d credits, %.1f points\n",
                totalCredits, totalPoints);
        System.out.printf("Pass/Fail courses: %d (not included)\n", passFailCourses);
        System.out.printf("GPA (graded courses only): %.2f\n", gpa);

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
        // Exclude Pass/No Pass courses from GPA calculation
        return !grade.equalsIgnoreCase("P") &&   // Pass
                !grade.equalsIgnoreCase("NP") &&  // No Pass
                !grade.equalsIgnoreCase("S") &&   // Satisfactory
                !grade.equalsIgnoreCase("U") &&   // Unsatisfactory
                !grade.equalsIgnoreCase("W") &&   // Withdrawn
                !grade.equalsIgnoreCase("I");     // Incomplete
    }

    @Override
    public String getStrategyName() {
        return "Pass/Fail Adjusted GPA";
    }

    @Override
    public String getDescription() {
        return "Calculates GPA only from letter-graded courses, excludes P/NP courses";
    }
}
