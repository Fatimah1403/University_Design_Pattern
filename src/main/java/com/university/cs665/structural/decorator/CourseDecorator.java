package com.university.cs665.structural.decorator;


import com.university.cs665.common.Student;
import com.university.cs665.common.faculty.Faculty;

/**
        * Abstract Decorator class for Decorator Pattern
 *
         * Design Pattern: Decorator Pattern
 * Role: Decorator
 *
         * This abstract class maintains a reference to a CourseComponent
 * and delegates all calls to it. Concrete decorators will override
 * specific methods to add functionality.
 */
public abstract class CourseDecorator implements CourseComponent {
    protected CourseComponent decoratedCourse;

    public CourseDecorator(CourseComponent decoratedCourse) {
        this.decoratedCourse = decoratedCourse;
    }

    // Default implementations delegate to the wrapped course

    @Override
    public String getCourseId() {
        return decoratedCourse.getCourseId();
    }

    @Override
    public String getName() {
        return decoratedCourse.getName();
    }

    @Override
    public String getDescription() {
        return decoratedCourse.getDescription();
    }

    @Override
    public double getCost() {
        return decoratedCourse.getCost();
    }

    @Override
    public int getCredits() {
        return decoratedCourse.getCredits();
    }

    @Override
    public int getEnrollmentLimit() {
        return decoratedCourse.getEnrollmentLimit();
    }

    @Override
    public Faculty getInstructor() {
        return decoratedCourse.getInstructor();
    }

    @Override
    public void display() {
        decoratedCourse.display();
    }

    @Override
    public String getPrerequisites() {
        return decoratedCourse.getPrerequisites();
    }
    @Override
    public boolean canEnroll(Student student) {
        return decoratedCourse.canEnroll(student);
    }


}
