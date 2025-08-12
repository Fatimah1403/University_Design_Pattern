package com.university.cs665.behavioural.observer;
import com.university.cs665.common.Course;
import com.university.cs665.common.Student;

/**
 * Concrete Observer for Students on Waitlist
 * Receives notifications about course openings
 *
 * Design Pattern: Observer Pattern
 * Role: Concrete Observer
 */
public class StudentObserver implements CourseObserver {
    private Student student;
    private boolean isWaitlisted;

    public StudentObserver(Student student) {
        this.student = student;
        this.isWaitlisted = false;
    }

    @Override
    public void onCourseFull(Course course, Student lastEnrolledStudent) {
        // Student doesn't need to know when course becomes full
        // unless they're trying to enroll
    }

    @Override
    public void onCourseOpeningAvailable(Course course, Student droppedStudent) {
        if (isWaitlisted) {
            System.out.println("   📧 EMAIL to " + student.getName() +
                    ": Opening available in " + course.getName() +
                    "! Check if you've been auto-enrolled.");
        }
    }

    @Override
    public void onStudentWaitListed(Course course, Student waitlistedStudent, int position) {
        if (waitlistedStudent.equals(student)) {
            isWaitlisted = true;
            System.out.println("   📧 EMAIL to " + student.getName() +
                    ": You are #" + position + " on the waitlist for " +
                    course.getName());
        }
    }

    @Override
    public void onEnrollmentUpdate(Course course, int enrolledCount, int waitlistCount) {
        // Check if student was auto-enrolled
        if (isWaitlisted && course.getEnrolledStudents().contains(student)) {
            isWaitlisted = false;
            System.out.println("   📧 URGENT EMAIL to " + student.getName() +
                    ": Congratulations! You've been enrolled in " + course.getName() +
                    " from the waitlist!");
        }
    }

    @Override
    public String getObserverName() {
        return "StudentObserver (" + student.getName() + ")";
    }

    public boolean isWaitlisted() {
        return isWaitlisted;
    }
}
