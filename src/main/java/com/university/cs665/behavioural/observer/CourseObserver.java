package com.university.cs665.behavioural.observer;

import com.university.cs665.common.Course;
import com.university.cs665.common.Student;

/**
 * Observer Interface for Observer Pattern
 *
 * Design Pattern: Observer Pattern
 * Role: Observer
 *
 * This interface defines the update methods that all observers must implement
 * to receive notifications about course events.
 */
public interface CourseObserver {
    /**
     * Called when a course reaches its enrollment limit
     * @param course The course that is now full
     * @param lastEnrolledStudent The student who took the last spot
     */
    void onCourseFull(Course course, Student lastEnrolledStudent);
    /**
     * Called when a spot opens up in a previously full course
     * @param course The course that now has an opening
     * @param droppedStudent The student who dropped the course
     */
    void onCourseOpeningAvailable(Course course, Student droppedStudent);
    /**
     * Called when a student is added to waitlist
     * @param course The course
     * @param waitListedStudent listed Student The student added to waitlist
     * @param position Their position in the waitlist
     */
    void onStudentWaitListed(Course course, Student waitListedStudent, int position);
    /**
     * Called when enrollment status changes
     * @param course The course
     * @param enrolledCount Current number of enrolled students
     * @param waitListCount Current number of waitlisted students
     */
    void onEnrollmentUpdate(Course course, int enrolledCount, int waitListCount);

    /**
     * Get observer name for identification
     */
    String getObserverName();
}
