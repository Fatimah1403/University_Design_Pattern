package com.university.cs665.behavioural.observer;
/**
 * Subject Interface for Observer Pattern
 *
 * Design Pattern: Observer Pattern
 * Role: Subject
 *
 * This interface defines methods for managing observers
 */
public interface CourseSubject {
    /**
     * Attach an observer to receive notifications
     * @param observer The observer to attach
     */
    void attach(CourseObserver observer);
    /**
     * Detach an observer from receiving notifications
     * @param observer The observer to detach
     */
    void detach(CourseObserver observer);
    /**
     * Notify all observers of an event
     * @param eventType The type of event that occurred
     */
    void notifyObservers(CourseEventType eventType);

    enum CourseEventType {
        COURSE_FULL,
        COURSE_OPENING_AVAILABLE,
        STUDENT_WAITLISTED,
        ENROLLMENT_UPDATE

    }
}
