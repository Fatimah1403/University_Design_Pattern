package com.university.cs665.behavioural.observer;

import com.university.cs665.common.Chairperson;
import com.university.cs665.common.Course;
import com.university.cs665.common.Student;

/**
 * Concrete Observer for Chairperson
 * Receives notifications about course enrollment events
 *
 * Design Pattern: Observer Pattern
 * Role: Concrete Observer
 */
public class ChairpersonObserver implements CourseObserver {
    private Chairperson chairperson;
    private int notificationCount = 0;

    public ChairpersonObserver(Chairperson chairPerson) {
        this.chairperson = chairPerson;
    }
    @Override
    public void onCourseFull(Course course, Student lastEnrolledStudent) {
        notificationCount++;
        String message = String.format(
                "CHAIRPERSON ALERT #%d: Course %s (%s) is now FULL! Last student: %s",
                notificationCount, course.getCourseId(), course.getName(),
                lastEnrolledStudent.getName()
        );
        chairperson.receiveNotification(message);
        // Chairperson might take action
        System.out.println("   → Chairperson considering opening new section...");

    }
    @Override
    public void onCourseOpeningAvailable(Course course, Student droppedStudent) {
        notificationCount++;
        String message = String.format(
                "CHAIRPERSON INFO #%d: Opening available in %s. %s dropped the course.",
                notificationCount, course.getCourseId(), droppedStudent.getName()
        );

        chairperson.receiveNotification(message);
    }
    @Override
    public void onStudentWaitListed(Course course, Student waitlistedStudent, int position) {
        // Chairperson wants to know about long waitlists
        if (position > 5) {
            notificationCount++;
            String message = String.format(
                    "CHAIRPERSON CONCERN #%d: Course %s has %d students on waitlist!",
                    notificationCount, course.getCourseId(), position
            );

            chairperson.receiveNotification(message);
            System.out.println("   → Chairperson may need to open additional section");
        }
    }
    @Override
    public void onEnrollmentUpdate(Course course, int enrolledCount, int waitlistCount) {
        // Chairperson tracks courses nearing capacity
        double fillPercentage = (double) enrolledCount / course.getEnrollmentLimit() * 100;

        if (fillPercentage >= 90 && fillPercentage < 100) {
            System.out.println("   → Chairperson noted: " + course.getCourseId() +
                    " is " + String.format("%.0f%%", fillPercentage) + " full");
        }
    }
    @Override
    public String getObserverName() {
        return "ChairpersonObserver (" + chairperson.getName() + ")";
    }

    public int getNotificationCount() {
        return notificationCount;
    }



}
