package com.university.cs665.structural.decorator;

import com.university.cs665.common.Student;
import com.university.cs665.common.faculty.Faculty;
import com.university.cs665.creational.factorypattern.PersonFactory;

/**
 * Demonstration of Decorator Pattern for Course Enhancement
 * Shows how courses can be dynamically enhanced with additional features
 */
public class DecoratorPatternTest {
    public static void main(String[] args) {
        System.out.println("========================================================");
        System.out.println("          DECORATOR PATTERN DEMONSTRATION              ");
        System.out.println("========================================================\n");

        // Create an instructor
        Faculty profSmith = (Faculty) PersonFactory.createPerson(
                PersonFactory.PersonType.FULLTIME_FACULTY,
                "Dr. Smith",
                "F001",
                "smith@university.edu"
        );

        System.out.println("PART 1: Basic Course Without Decorations");
        System.out.println("========================================");

        // Create a basic course
        BasicCourse cs101 = new BasicCourse("CS101", "Introduction to Programming",
                500.0, 3, 30);
        cs101.setInstructor(profSmith);
        cs101.setPrerequisites("Basic Math");

        CourseComponent basicCourse = cs101;
        basicCourse.display();

        System.out.println("\n\nPART 2: Course with Lab Component");
        System.out.println("==================================");

        // Add lab component
        CourseComponent courseWithLab = new LabDecorator(basicCourse,
                "Wednesdays 2-4 PM");
        courseWithLab.display();

        System.out.println("\n\nPART 3: Online Course with Lab");
        System.out.println("===============================");

        // Add online delivery to the lab course
        CourseComponent onlineLabCourse = new OnlineDecorator(courseWithLab, "Zoom");
        onlineLabCourse.display();

        System.out.println("\n\nPART 4: Full Honors Online Lab Course");
        System.out.println("=====================================");

        // Add honors section to online lab course
        CourseComponent fullDecoratedCourse = new HonorsDecorator(onlineLabCourse,
                "Research Project on Compiler Design");
        fullDecoratedCourse.display();

        System.out.println("\n\nPART 5: Different Combination - Basic + Online");
        System.out.println("==============================================");

        // Create another basic course
        BasicCourse cs201 = new BasicCourse("CS201", "Data Structures",
                600.0, 3, 40);
        cs201.setInstructor(profSmith);

        // Just make it online (no lab)
        CourseComponent onlyOnlineCourse = new OnlineDecorator(cs201, "Canvas");
        onlyOnlineCourse.display();

        System.out.println("\n\nPART 6: Cost Comparison");
        System.out.println("=======================");

        System.out.println("\nCost Breakdown:");
        System.out.println("Basic CS101: $" +
                String.format("%.2f", basicCourse.getCost()));
        System.out.println("CS101 + Lab: $" +
                String.format("%.2f", courseWithLab.getCost()));
        System.out.println("CS101 + Lab + Online: $" +
                String.format("%.2f", onlineLabCourse.getCost()));
        System.out.println("CS101 + Lab + Online + Honors: $" +
                String.format("%.2f", fullDecoratedCourse.getCost()));

        System.out.println("\n\nPART 7: Dynamic Enhancement Demo");
        System.out.println("================================");

        // Show how we can dynamically add features
        System.out.println("Starting with basic CS301 course...");
        CourseComponent cs301 = new BasicCourse("CS301", "Algorithms",
                700.0, 3, 25);
        System.out.println("Cost: $" + String.format("%.2f", cs301.getCost()));

        System.out.println("\nDepartment decides to add lab...");
        cs301 = new LabDecorator(cs301, "Fridays 3-5 PM");
        System.out.println("New cost: $" + String.format("%.2f", cs301.getCost()));

        System.out.println("\nDue to demand, making it online too...");
        cs301 = new OnlineDecorator(cs301, "Blackboard");
        System.out.println("Final cost: $" + String.format("%.2f", cs301.getCost()));
        System.out.println("Final enrollment limit: " + cs301.getEnrollmentLimit());

        System.out.println("\n\nPART 8: Student Enrollment Check");
        System.out.println("================================");

        // Create a student
        Student alice = new Student("Alice", "S001", "alice@univ.edu", null);

        System.out.println("\nChecking if Alice can enroll in honors course:");
        boolean canEnroll = fullDecoratedCourse.canEnroll(alice);
        System.out.println("Can enroll: " + canEnroll);

        System.out.println("\n========================================================");
        System.out.println("DECORATOR PATTERN BENEFITS:");
        System.out.println("1. Add features without modifying existing classes");
        System.out.println("2. Combine features in any order");
        System.out.println("3. Add/remove features at runtime");
        System.out.println("4. Each decorator has single responsibility");
        System.out.println("5. Cost and limits adjust automatically");
        System.out.println("========================================================");

    }
}
