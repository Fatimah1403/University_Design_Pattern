package com.university.cs665.behavioural.observer;

import com.university.cs665.common.Course;
import com.university.cs665.common.Student;
import java.util.HashMap;
import java.util.Map;

/**
 * Concrete Observer for Department Statistics
 * Tracks enrollment patterns and statistics
 *
 * Design Pattern: Observer Pattern
 * Role: Concrete Observer
 */
public class DepartmentObserver implements CourseObserver {
    private String departmentName;
    private Map<String, CourseStats> courseStatistics;

    public DepartmentObserver(String departmentName) {
        this.departmentName = departmentName;
        this.courseStatistics = new HashMap<>();
    }

    @Override
    public void onCourseFull(Course course, Student lastEnrolledStudent) {
        CourseStats stats = getOrCreateStats(course.getCourseId());
        stats.timesFull++;
        stats.lastFullTime = System.currentTimeMillis();

        System.out.println("   📊 DEPT STATS: " + course.getCourseId() +
                " has filled up " + stats.timesFull + " times this semester");
    }

    @Override
    public void onCourseOpeningAvailable(Course course, Student droppedStudent) {
        CourseStats stats = getOrCreateStats(course.getCourseId());
        stats.totalDrops++;

        System.out.println("   📊 DEPT STATS: " + course.getCourseId() +
                " total drops: " + stats.totalDrops);
    }

    @Override
    public void onStudentWaitListed(Course course, Student waitlistedStudent, int position) {
        CourseStats stats = getOrCreateStats(course.getCourseId());
        stats.maxWaitlistSize = Math.max(stats.maxWaitlistSize, position);
        stats.totalWaitlisted++;

        System.out.println("   📊 DEPT STATS: " + course.getCourseId() +
                " max waitlist size: " + stats.maxWaitlistSize);
    }

    @Override
    public void onEnrollmentUpdate(Course course, int enrolledCount, int waitlistCount) {
        CourseStats stats = getOrCreateStats(course.getCourseId());
        stats.currentEnrolled = enrolledCount;
        stats.currentWaitlist = waitlistCount;

        // Track high-demand courses
        if (waitlistCount > 10) {
            System.out.println("   📊 HIGH DEMAND ALERT: " + course.getCourseId() +
                    " has " + waitlistCount + " students waiting!");
        }
    }

    @Override
    public String getObserverName() {
        return "DepartmentObserver (" + departmentName + ")";
    }

    private CourseStats getOrCreateStats(String courseId) {
        return courseStatistics.computeIfAbsent(courseId, k -> new CourseStats());
    }

    public void printReport() {
        System.out.println("\n📊 DEPARTMENT ENROLLMENT REPORT");
        System.out.println("================================");
        for (Map.Entry<String, CourseStats> entry : courseStatistics.entrySet()) {
            System.out.println("Course: " + entry.getKey());
            System.out.println("  Times Full: " + entry.getValue().timesFull);
            System.out.println("  Total Drops: " + entry.getValue().totalDrops);
            System.out.println("  Max Waitlist: " + entry.getValue().maxWaitlistSize);
            System.out.println("  Total Waitlisted: " + entry.getValue().totalWaitlisted);
            System.out.println();
        }
    }
    // Inner class to track statistics
    private static class CourseStats {
        int timesFull = 0;
        int totalDrops = 0;
        int maxWaitlistSize = 0;
        int totalWaitlisted = 0;
        int currentEnrolled = 0;
        int currentWaitlist = 0;
        long lastFullTime = 0;
    }
}
