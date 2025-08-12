package com.university.cs665.behavioural.observer;

import com.university.cs665.common.Student;
import com.university.cs665.common.Chairperson;
import com.university.cs665.common.faculty.Faculty;
import com.university.cs665.creational.factorypattern.PersonFactory;

/**
 * Demonstration of Observer Pattern for Course Enrollment Notifications
 * Shows how different observers receive notifications about course events
 */
public class ObserverTest {
    public static void main(String[] args) {
        System.out.println("========================================================");
        System.out.println("           OBSERVER PATTERN DEMONSTRATION              ");
        System.out.println("========================================================\n");

        // Create chairperson
        Chairperson chairperson = (Chairperson) PersonFactory.createPerson(
                PersonFactory.PersonType.CHAIRPERSON,
                "Dr. Williams",
                "C001",
                "williams@university.edu"
        );

        // Create faculty
        Faculty profSmith = (Faculty) PersonFactory.createPerson(
                PersonFactory.PersonType.FULLTIME_FACULTY,
                "Dr. Smith",
                "F001",
                "smith@university.edu"
        );

        System.out.println("PART 1: Setting Up Observable Course");
        System.out.println("====================================\n");

        // Create an observable course with small limit for demo
        ObservableCourse cs101 = new ObservableCourse("CS101",
                "Introduction to Programming", 3); // Only 3 seats!
        cs101.setInstructor(profSmith);

        // Create observers
        ChairpersonObserver chairpersonObserver = new ChairpersonObserver(chairperson);
        DepartmentObserver deptObserver = new DepartmentObserver("Computer Science");

        // Attach observers
        cs101.attach(chairpersonObserver);
        cs101.attach(deptObserver);

        cs101.displayStatus();

        System.out.println("\n\nPART 2: Students Enrolling (Course Fills Up)");
        System.out.println("============================================\n");

        // Create students
        Student alice = new Student("Alice", "S001", "alice@univ.edu", null);
        Student bob = new Student("Bob", "S002", "bob@univ.edu", null);
        Student charlie = new Student("Charlie", "S003", "charlie@univ.edu", null);
        Student david = new Student("David", "S004", "david@univ.edu", null);
        Student eve = new Student("Eve", "S005", "eve@univ.edu", null);

        // Enroll students - course will fill at 3
        System.out.println("Enrolling Alice:");
        cs101.addStudent(alice);

        System.out.println("\nEnrolling Bob:");
        cs101.addStudent(bob);

        System.out.println("\nEnrolling Charlie (will fill the course):");
        cs101.addStudent(charlie);

        System.out.println("\n\nPART 3: Students Added to Waitlist");
        System.out.println("==================================\n");

        // David wants to observe the course for openings
        StudentObserver davidObserver = new StudentObserver(david);
        cs101.attach(davidObserver);

        System.out.println("Enrolling David (will be waitlisted):");
        cs101.addStudent(david);

        // Eve also wants notifications
        StudentObserver eveObserver = new StudentObserver(eve);
        cs101.attach(eveObserver);

        System.out.println("\nEnrolling Eve (will be waitlisted):");
        cs101.addStudent(eve);

        cs101.displayStatus();

        System.out.println("\n\nPART 4: Student Drops - Automatic Enrollment from Waitlist");
        System.out.println("=========================================================\n");

        System.out.println("Alice drops the course:");
        cs101.dropStudent(alice);

        cs101.displayStatus();

        System.out.println("\n\nPART 5: Multiple Drops and Notifications");
        System.out.println("========================================\n");

        System.out.println("Bob drops the course:");
        cs101.dropStudent(bob);

        cs101.displayStatus();

        System.out.println("\n\nPART 6: More Students Join Waitlist");
        System.out.println("===================================\n");

        // Create more students
        Student frank = new Student("Frank", "S006", "frank@univ.edu", null);
        Student grace = new Student("Grace", "S007", "grace@univ.edu", null);
        Student henry = new Student("Henry", "S008", "henry@univ.edu", null);

        System.out.println("Multiple students trying to enroll:");
        cs101.addStudent(frank);
        cs101.addStudent(grace);
        cs101.addStudent(henry);

        System.out.println("\n\nPART 7: Department Statistics Report");
        System.out.println("===================================");

        deptObserver.printReport();

        System.out.println("\n\nPART 8: Chairperson Notification Summary");
        System.out.println("========================================\n");

        System.out.println("Total notifications received by chairperson: " +
                chairpersonObserver.getNotificationCount());
        System.out.println("\nChairperson's notification log:");
        for (String notification : chairperson.getNotifications()) {
            System.out.println("  • " + notification);
        }

        System.out.println("\n\nPART 9: Dynamic Observer Management");
        System.out.println("===================================\n");

        System.out.println("Current observer count: " + cs101.getObserverCount());

        System.out.println("\nDetaching student observers who are enrolled...");
        cs101.detach(davidObserver); // David is now enrolled
        cs101.detach(eveObserver);   // Eve is now enrolled

        System.out.println("Observer count after detaching: " + cs101.getObserverCount());

        System.out.println("\n========================================================");
        System.out.println("OBSERVER PATTERN BENEFITS DEMONSTRATED:");
        System.out.println("1. Loose coupling - Chairperson doesn't know about Course internals");
        System.out.println("2. Dynamic subscription - Students can observe when waitlisted");
        System.out.println("3. Multiple observers - Chair, Dept, Students all get notifications");
        System.out.println("4. Different reactions - Each observer handles events differently");
        System.out.println("5. Real-time updates - Immediate notification of important events");
        System.out.println("========================================================");
    }
}
