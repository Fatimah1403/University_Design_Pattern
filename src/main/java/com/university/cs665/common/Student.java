package com.university.cs665.common;

import com.university.cs665.common.faculty.Faculty;
import com.university.cs665.common.program.Program;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Student extends Person {
    private Program program;
    private int currentYear;
    private int currentSemester;
    private Faculty advisor;
    private List<Course> enrolledCourses;
    private Map<Course, String> completedCourses;

    public Student(String id, String name, String email, Program program) {
        super(id, name, email);
        this.program = program;
        this.currentYear = 1;
        this.currentSemester = 1;
        this.enrolledCourses = new ArrayList<>();
        this.completedCourses = new HashMap<>();
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public boolean enrollInCourse(Course course) {
        if (enrolledCourses.size() >= 8) {
            System.out.println("Cannot enroll in more than 8 courses");
            return false;
        }
        if (course.addStudent(this)) {
            enrolledCourses.add(course);
            return true;
        } else {
            return false;
        }
    }

    public void dropCourse(Course course) {
        if (enrolledCourses.remove(course)) {
            course.dropStudent(this);
        }
    }

    /**
     * Complete a course with a grade
     * @param course The course to complete
     * @param grade The grade received (A, B, C, D, F, P, NP, etc.)
     */
    public void completeCourse(Course course,  String grade) {
        // Remove from enrolled courses
        enrolledCourses.remove(course);
        // Add to completed courses
        completedCourses.put(course, grade);
        System.out.println(getName() + " completed " + course.getName() + " with a " + grade);
    }
    /**
     * Get all completed courses with grades
     * @return Map of courses to grades
     */
    public Map<Course, String> getCompletedCourses() {
        return new HashMap<>(completedCourses); // Return a copy to preserve encapsulation
    }

    /**
     * Calculate current GPA (simple version)
     * @return GPA based on completed courses
     */
    public double calculateGPA() {
        if (completedCourses.isEmpty()) {
            return 0.0;
        }

        double totalPoints = 0.0;
        int totalCredits = 0;

        for (Map.Entry<Course, String> entry : completedCourses.entrySet()) {
            Course course = entry.getKey();
            String grade = entry.getValue();

            // Skip pass/fail courses
            if (grade.equals("P") || grade.equals("NP") || grade.equals("W") || grade.equals("I")) {
                continue;
            }

            double gradePoints = gradeToPoints(grade);
            totalPoints += gradePoints * course.getCredits();
            totalCredits += course.getCredits();
        }

        return totalCredits > 0 ? totalPoints / totalCredits : 0.0;
    }
    /**
     * Convert grade to points (helper method)
     */
    private double gradeToPoints(String grade) {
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

    /**
     * Get transcript as a string
     */
    public String getTranscript() {
        StringBuilder transcript = new StringBuilder();
        transcript.append("Transcript for: ").append(getName()).append("\n");
        transcript.append("Program: ").append(program).append("\n");
        transcript.append("Year: ").append(currentYear).append(", Semester: ").append(currentSemester).append("\n\n");

        transcript.append("Completed Courses:\n");
        transcript.append("-----------------\n");
        for (Map.Entry<Course, String> entry : completedCourses.entrySet()) {
            Course course = entry.getKey();
            String grade = entry.getValue();
            transcript.append(String.format("%s - %s: %s (%d credits)\n",
                    course.getCourseId(), course.getName(), grade, course.getCredits()));
        }

        transcript.append("\nCurrently Enrolled:\n");
        transcript.append("------------------\n");
        for (Course course : enrolledCourses) {
            transcript.append(String.format("%s - %s (%d credits)\n",
                    course.getCourseId(), course.getName(), course.getCredits()));
        }

        transcript.append("\nGPA: ").append(String.format("%.2f", calculateGPA()));

        return transcript.toString();
    }


    // Getters and setters
    public Program getProgram() { return program; }
    public int getCurrentYear() { return currentYear; }
    public int getCurrentSemester() { return currentSemester; }
    public Faculty getAdvisor() { return advisor; }
    public void setAdvisor(Faculty advisor) { this.advisor = advisor; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }

    // Progress to next semester
    public void progressToNextSemester() {
        currentSemester++;
        if (currentSemester > 2) {
            currentSemester = 1;
            currentYear++;
        }
        System.out.println(getName() + " progressed to Year " + currentYear + ", Semester " + currentSemester);
    }
}
