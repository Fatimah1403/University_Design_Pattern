package com.university.cs665.common;

import com.university.cs665.common.faculty.Faculty;
import com.university.cs665.creational.builder.CourseBuilder;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String courseId;
    private String name;
    private String description;
    private String syllabus;
    private int credits;
    private Faculty instructor;
    private int enrollmentLimit;
    private List<Student> enrolledStudents;
    private List<Student> waitList;

    // Additional attributes for Builder
    private List<String> prerequisites = new ArrayList<>();
    private String department;
    private String level;
    private boolean hasLab;
    private boolean isOnline;

    public Course(String courseId, String name, int enrollmentLimit) {
        this.courseId = courseId;
        this.name = name;
        this.enrollmentLimit = enrollmentLimit;
        this.credits = 4; // The default as per the requirements
        this.enrolledStudents = new ArrayList<>();
        this.waitList = new ArrayList<>();
        this.prerequisites = new ArrayList<>();
        this.department = "Computer Science";
        this.level = "Undergraduate";
        this.hasLab = false;
        this.isOnline = false;
    }
    /**
     * Static method to get a builder
     */
    public static CourseBuilder builder() {
        return new CourseBuilder();
    }

        // Enrollment methods
    public boolean addStudent(Student student) {
        if (enrolledStudents.size() < enrollmentLimit) {
            enrolledStudents.add(student);
            return true;
        } else {
            // Add to waitlist
            waitList.add(student);
            System.out.println("Course " + name + " is full. " + student.getName() + " added to waitlist.");
            return false;
        }
    }

    public void dropStudent(Student student) {
        if (enrolledStudents.remove(student)) {
            System.out.println(student.getName() + " dropped from " + name);

            // If there is someone  on the waitlist, enroll them
            if (!waitList.isEmpty()) {
                Student waitListedStudent = waitList.remove(0);
                enrolledStudents.add(waitListedStudent);
                System.out.println("NOTIFICATION: " + waitListedStudent.getName() +
                        " has been enrolled from waitList to " + name);
            }
        }
    }
    public boolean isFull() {
        return enrolledStudents.size() >= enrollmentLimit;
    }

    public String format() {
        StringBuilder html = new StringBuilder();
        html.append("<html><h3>").append(courseId).append(" - ").append(name).append("</h3>");
        html.append("<p><b>Credits:</b> ").append(credits).append("</p>");
        html.append("<p><b>Level:</b> ").append(level).append("</p>");
        html.append("<p><b>Department:</b> ").append(department).append("</p>");

        if (instructor != null) {
            html.append("<p><b>Instructor:</b> ").append(instructor.getName()).append("</p>");
        }

        if (!prerequisites.isEmpty()) {
            html.append("<p><b>Prerequisites:</b> ");
            html.append(String.join(", ", prerequisites)).append("</p>");
        }

        html.append("<p><b>Enrollment:</b> ").append(enrolledStudents.size())
                .append("/").append(enrollmentLimit).append("</p>");
        html.append("<p><b>Waitlist:</b> ").append(waitList.size()).append("</p>");

        if (hasLab) {
            html.append("<p><em>This course includes a lab component</em></p>");
        }
        if (isOnline) {
            html.append("<p><em>This course is available online</em></p>");
        }

        html.append("</html>");
        return html.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Course: ").append(courseId).append(" - ").append(name);
        sb.append(" (").append(level).append(")");
        if (hasLab) sb.append(" [Lab]");
        if (isOnline) sb.append(" [Online]");
        sb.append("\n  Enrollment: ").append(enrolledStudents.size())
                .append("/").append(enrollmentLimit);
        if (!waitList.isEmpty()) {
            sb.append(" (Waitlist: ").append(waitList.size()).append(")");
        }
        return sb.toString();
    }
    // Getters
    public String getCourseId() { return courseId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getSyllabus() { return syllabus; }
    public void setSyllabus(String syllabus) { this.syllabus = syllabus; }
    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }
    public Faculty getInstructor() { return instructor; }
    public void setInstructor(Faculty instructor) { this.instructor = instructor; }
    public int getEnrollmentLimit() { return enrollmentLimit; }
    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    public List<Student> getWaitlist() { return waitList; }

    // New getters/setters for Builder
    public void addPrerequisite(String prereq) { prerequisites.add(prereq); }
    public List<String> getPrerequisites() { return prerequisites; }
    public void setDepartment(String department) { this.department = department; }
    public String getDepartment() { return department; }
    public void setLevel(String level) { this.level = level; }
    public String getLevel() { return level; }
    public void setHasLab(boolean hasLab) { this.hasLab = hasLab; }
    public boolean hasLab() { return hasLab; }
    public void setIsOnline(boolean isOnline) { this.isOnline = isOnline; }
    public boolean isOnline() { return isOnline; }


}
