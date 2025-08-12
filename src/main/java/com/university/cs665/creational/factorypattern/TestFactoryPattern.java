package com.university.cs665.creational.factorypattern;
import com.university.cs665.common.*;
import com.university.cs665.common.faculty.FullTimeFaculty;
import com.university.cs665.common.faculty.PartTimeFaculty;
import com.university.cs665.common.program.*;

/**
 * Test Runner for Factory Pattern
 * Demonstrates the creation of different types of people using the Factory Pattern
 */
public class TestFactoryPattern {
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("FACTORY PATTERN DEMONSTRATION");
        System.out.println("===========================================\n");

        // Create a program for students
        Program csProgram = new DegreeProgram("Computer Science", "BS", 4);
        Program msProgram = new DegreeProgram("Computer Science", "MS", 2);

        System.out.println("1. Creating different types of people using Factory Pattern:\n");

        // Create a Student using factory
        Person student1 = PersonFactory.createPerson(
                PersonFactory.PersonType.STUDENT,
                "John Doe",
                "S001",
                "john@university.edu",
                csProgram
        );
        System.out.println("Created: " + student1);

        // Create another Student
        Person student2 = PersonFactory.createPerson(
                "STUDENT",  // Using string type
                "Jane Smith",
                "S002",
                "jane@university.edu",
                msProgram
        );
        System.out.println("Created: " + student2);

        // Create Full-time Faculty (Graduate Advisor)
        Person faculty1 = PersonFactory.createPerson(
                PersonFactory.PersonType.FULLTIME_FACULTY,
                "Dr. Robert Johnson",
                "F001",
                "rjohnson@university.edu",
                true,  // isGradAdvisor
                false  // isUndergradAdvisor
        );
        System.out.println("Created: " + faculty1);

        // Create Full-time Faculty (Undergrad Advisor)
        Person faculty2 = PersonFactory.createPerson(
                PersonFactory.PersonType.FULLTIME_FACULTY,
                "Dr. Sarah Williams",
                "F002",
                "swilliams@university.edu",
                false, // isGradAdvisor
                true   // isUndergradAdvisor
        );
        System.out.println("Created: " + faculty2);

        // Create Part-time Faculty
        Person faculty3 = PersonFactory.createPerson(
                PersonFactory.PersonType.PARTTIME_FACULTY,
                "Prof. Michael Brown",
                "F003",
                "mbrown@university.edu"
        );
        System.out.println("Created: " + faculty3);

        // Create Chairperson
        Person chairperson = PersonFactory.createPerson(
                PersonFactory.PersonType.CHAIRPERSON,
                "Dr. Elizabeth Davis",
                "C001",
                "edavis@university.edu"
        );
        System.out.println("Created: " + chairperson);

        System.out.println("\n2. Demonstrating polymorphism with factory-created objects:\n");

        // All objects can use Person methods
        student1.sendQuery("When is the registration deadline?");
        faculty1.sendQuery("Request for research funding approval");
        chairperson.sendQuery("Department meeting schedule");

        System.out.println("\n3. Demonstrating specific behaviors:\n");

        // Cast to specific types to access specialized methods
        if (faculty1 instanceof FullTimeFaculty) {
            FullTimeFaculty fullTime = (FullTimeFaculty) faculty1;
            System.out.println(fullTime.getName() + " can teach " +
                    fullTime.getMaxCourses() + " courses per semester");
            System.out.println("Is Graduate Advisor: " + fullTime.isGradAdvisor());
        }

        if (faculty3 instanceof PartTimeFaculty) {
            PartTimeFaculty partTime = (PartTimeFaculty) faculty3;
            System.out.println(partTime.getName() + " can teach " +
                    partTime.getMaxCourses() + " course per semester");
        }

        if (chairperson instanceof Chairperson) {
            Chairperson chair = (Chairperson) chairperson;
            System.out.println(chair.getName() + " can teach " +
                    chair.getMaxCourses() + " course per semester");
        }

        System.out.println("\n4. Error handling in Factory:\n");

        try {
            // Try to create an invalid person type
            Person invalid = PersonFactory.createPerson(
                    "INVALID_TYPE",
                    "Test",
                    "T001",
                    "test@university.edu"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        System.out.println("\n===========================================");
        System.out.println("FACTORY PATTERN BENEFITS:");
        System.out.println("1. Centralized object creation logic");
        System.out.println("2. Easy to add new person types");
        System.out.println("3. Consistent initialization of objects");
        System.out.println("4. Reduces coupling between classes");
        System.out.println("===========================================");
    }
}
