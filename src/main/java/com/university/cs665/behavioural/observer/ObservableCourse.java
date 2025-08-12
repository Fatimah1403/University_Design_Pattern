package com.university.cs665.behavioural.observer;

import com.university.cs665.common.Course;
import com.university.cs665.common.Student;

import java.util.List;

/**
 * Concrete Subject in Observer Pattern
 * An enhanced Course class that notifies observers of enrollment events
 *
 * Design Pattern: Observer Pattern
 * Role: Concrete Subject
 */
public class ObservableCourse extends Course implements CourseSubject {
    private List<CourseObserver> observers;
    private Student lastEnrolledStudent;
    private Student lastDroppedStudent;

    public ObservableCourse(String courseId, String name, int enrollmentLimit) {
        super(courseId, name, enrollmentLimit);
        this.observers = new java.util.ArrayList<>();

    }
    @Override
    public void attach(CourseObserver observer) {
       if (!observers.contains(observer)) {
            observers.add(observer);
           System.out.println("Observer attached: " + observer.getObserverName() +
                   " to course " + getName());
        }
    }
    @Override
    public void detach(CourseObserver observer) {
        observers.remove(observer);
        System.out.println("Observer detached: " + observer.getObserverName() +
                " from course " + getName());
    }
    @Override
    public void notifyObservers(CourseEventType eventType) {
        System.out.println("\n🔔 Notifying observers about: " + eventType +
                " for course " + getName());
        for (CourseObserver observer : observers) {
           switch (eventType) {
               case COURSE_FULL:
                   observer.onCourseFull(this, lastEnrolledStudent);
                   break;
               case COURSE_OPENING_AVAILABLE:
                   observer.onCourseOpeningAvailable(this, lastEnrolledStudent);
                   break;
               case STUDENT_WAITLISTED:
                   observer.onStudentWaitListed(this,
                           getWaitlist().get(getWaitlist().size() - 1),
                           getWaitlist().size());
                   break;
               case ENROLLMENT_UPDATE:
                   observer.onEnrollmentUpdate(this,
                           getEnrolledStudents().size(),
                           getWaitlist().size());
                   break;
           }
        }
    }
    @Override
    public void dropStudent(Student student) {
        boolean wasFullBefore = isFull();

        if (getEnrolledStudents().remove(student)) {
            lastDroppedStudent = student;
            System.out.println("✓ " + student.getName() + " dropped from " + getName());

            // If there's someone on waitlist, enroll them
            if (!getWaitlist().isEmpty()) {
                Student waitlistedStudent = getWaitlist().remove(0);
                getEnrolledStudents().add(waitlistedStudent);
                lastEnrolledStudent = waitlistedStudent;

                System.out.println("✓ AUTO-ENROLLED: " + waitlistedStudent.getName() +
                        " has been enrolled from waitlist to " + getName());
            }

            // Notify about enrollment update
            notifyObservers(CourseEventType.ENROLLMENT_UPDATE);

            // If course was full and now has opening
            if (wasFullBefore && !isFull() && getWaitlist().isEmpty()) {
                notifyObservers(CourseEventType.COURSE_OPENING_AVAILABLE);
            }
        }
    }
    /**
     * Get observer count for testing
     */
    public int getObserverCount() {
        return observers.size();
    }
    /**
     * Display current status
     */
    public void displayStatus() {
        System.out.println("\n📊 Course Status: " + getCourseId() + " - " + getName());
        System.out.println("   Enrolled: " + getEnrolledStudents().size() + "/" + getEnrollmentLimit());
        System.out.println("   Waitlist: " + getWaitlist().size());
        System.out.println("   Observers: " + observers.size());
    }


}
