package com.university.cs665.behavioural.strategy;

import com.university.cs665.common.Course;

import java.util.Map;

/**
 * Strategy Interface for GPA Calculation
 *
 * Design Pattern: Strategy Pattern
 * Role: Strategy
 *
 * This interface defines the contract for all GPA calculation strategies.
 * Different implementations can provide various ways to calculate GPA.
 */

public interface GPACalculationStrategy {


    /**
     * Calculate GPA based on courses and grades
     * @param courseGrades Map of courses to their grades
     * @return calculated GPA
     */
    double calculateGPA(Map<Course, String> courseGrades);


    /**
     * Get the name of this calculation strategy
     * @return strategy name
     */
    String getStrategyName();


    /**
     * Get description of how this strategy works
     * @return strategy description
     */
    String getDescription();
    /**
     * Convert letter grade to grade points
     * @param grade Letter grade (A, B, C, D, F)
     * @return grade points
     */
    double gradeToPoints(String grade);


    /**
     * Check if a course should be included in GPA calculation
     * @param course The course to check
     * @param grade The grade received
     * @return true if course should be included
     */
    boolean shouldIncludeCourse(Course course, String grade);
}
