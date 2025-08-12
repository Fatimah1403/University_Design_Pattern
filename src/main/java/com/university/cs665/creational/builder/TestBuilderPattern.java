package com.university.cs665.creational.builder;

import com.university.cs665.common.*;
import com.university.cs665.common.faculty.*;
import com.university.cs665.creational.factorypattern.PersonFactory;

/**
 * Demonstration of Builder Pattern for Course Creation
 * Shows how Builder Pattern helps create complex objects step by step
 */
public class TestBuilderPattern {

    public static void main(String[] args) {
        System.out.println("========================================================");
        System.out.println("           BUILDER PATTERN DEMONSTRATION               ");
        System.out.println("========================================================\n");

        // First, create some instructors using Factory Pattern
        FullTimeFaculty profSmith = (FullTimeFaculty) PersonFactory.createPerson(
                PersonFactory.PersonType.FULLTIME_FACULTY,
                "Dr. Smith",
                "F001",
                "smith@university.edu"
        );

        PartTimeFaculty profJones = (PartTimeFaculty) PersonFactory.createPerson(
                PersonFactory.PersonType.PARTTIME_FACULTY,
                "Prof. Jones",
                "F002",
                "jones@university.edu"
        );

        System.out.println("\nPART 1: Problem Without Builder Pattern");
        System.out.println("----------------------------------------");

        // Without Builder - using regular constructor (confusing!)
        Course oldWayCourse = new Course("CS100", "Basic Programming", 25);
        oldWayCourse.setDescription("A basic course");
        oldWayCourse.setSyllabus("Week 1: Intro...");
        oldWayCourse.setInstructor(profSmith);
        // Have to call many setters separately - easy to forget!

        System.out.println("Created course the old way (multiple setter calls):");
        System.out.println("  " + oldWayCourse);

        System.out.println("\n========================================================");
        System.out.println("PART 2: Creating Courses with Builder Pattern");
        System.out.println("========================================================\n");

        // Example 1: Simple undergraduate course
        System.out.println("1. Building a Simple Undergraduate Course:");
        System.out.println("-------------------------------------------");
        Course cs101 = new CourseBuilder()
                .setCourseId("CS101")
                .setName("Introduction to Programming")
                .setDescription("Learn the fundamentals of programming using Java")
                .setEnrollmentLimit(30)
                .setInstructor(profSmith)
                .setLevel("Undergraduate")
                .build();

        System.out.println("\nCreated: " + cs101);

        // Example 2: Complex graduate course with prerequisites and lab
        System.out.println("\n2. Building a Complex Graduate Course:");
        System.out.println("--------------------------------------");
        Course cs501 = new CourseBuilder()
                .setCourseId("CS501")
                .setName("Advanced Algorithms")
                .setDescription("In-depth study of algorithm design and analysis")
                .setSyllabus("Week 1: Complexity Analysis\nWeek 2: Dynamic Programming\n...")
                .setEnrollmentLimit(20)
                .setInstructor(profSmith)
                .setLevel("Graduate")
                .addPrerequisite("CS201 - Data Structures")
                .addPrerequisite("CS301 - Algorithms")
                .addPrerequisite("MATH201 - Discrete Mathematics")
                .setHasLab(true)
                .setDepartment("Computer Science")
                .build();

        System.out.println("\nCreated: " + cs501);

        // Example 3: Online course
        System.out.println("\n3. Building an Online/Part-time Course:");
        System.out.println("-----------------------------");
        Course cs201Online = new CourseBuilder()
                .setCourseId("CS201-ONL")
                .setName("Data Structures (Online)")
                .setDescription("Online version of the data structures course")
                .setEnrollmentLimit(50)  // Higher limit for online
                .setInstructor(profJones)
                .setLevel("Undergraduate")
                .addPrerequisite("CS101")
                .setIsOnline(true)
                .build();

        System.out.println("\nCreated: " + cs201Online);

        // Example 4: Using builder with reset for multiple courses
        System.out.println("\n4. Using Builder Reset for Multiple Courses:");
        System.out.println("--------------------------------------------");
        CourseBuilder reusableBuilder = new CourseBuilder();

        // Build first course
        Course math101 = reusableBuilder
                .setCourseId("MATH101")
                .setName("Calculus I")
                .setEnrollmentLimit(35)
                .setDepartment("Mathematics")
                .build();

        System.out.println("\nFirst course: " + math101);

        // Reset and build second course
        Course math102 = reusableBuilder
                .reset()  // Clear previous values
                .setCourseId("MATH102")
                .setName("Calculus II")
                .setEnrollmentLimit(30)
                .setDepartment("Mathematics")
                .addPrerequisite("MATH101")
                .build();

        System.out.println("Second course: " + math102);

        System.out.println("\n========================================================");
        System.out.println("PART 3: Builder Pattern with Validation");
        System.out.println("========================================================\n");

        // Example 5: Validation - trying to build invalid course
        System.out.println("Attempting to build course without required fields:");
        try {
            Course invalidCourse = new CourseBuilder()
                    .setName("Invalid Course")
                    // Missing courseId and enrollmentLimit!
                    .build();
        } catch (IllegalStateException e) {
            System.out.println("✗ Error caught: " + e.getMessage());
        }

        System.out.println("\n========================================================");
        System.out.println("PART 4: Benefits of Builder Pattern");
        System.out.println("========================================================\n");

        System.out.println("1. READABILITY:");
        System.out.println("   - Clear what each parameter represents");
        System.out.println("   - Method chaining makes code fluent");

        System.out.println("\n2. FLEXIBILITY:");
        System.out.println("   - Can omit optional parameters");
        System.out.println("   - Can build in any order");

        System.out.println("\n3. VALIDATION:");
        System.out.println("   - Ensures object is valid before creation");
        System.out.println("   - Catches errors early");

        System.out.println("\n4. IMMUTABILITY:");
        System.out.println("   - Once built, course core properties don't change");
        System.out.println("   - Safer in multi-threaded environments");

        System.out.println("\n========================================================");
        System.out.println("PART 5: Builder Pattern in Enrollment System");
        System.out.println("========================================================\n");

        // Create students
        Student student1 = new Student("Alice", "S001", "alice@univ.edu", null);
        Student student2 = new Student("Bob", "S002", "bob@univ.edu", null);
        Student student3 = new Student("Charlie", "S003", "charlie@univ.edu", null);

        // Use the builder-created course for enrollment
        System.out.println("Enrolling students in " + cs101.getName() + ":");
        student1.enrollInCourse(cs101);
        student2.enrollInCourse(cs101);

        System.out.println("\nCourse details (HTML format preview):");
        // Show formatted output (would be HTML in real system)
        System.out.println(cs101.format().replaceAll("<[^>]*>", "")); // Remove HTML tags for console

        System.out.println("\n========================================================");
        System.out.println("          BUILDER PATTERN DEMO COMPLETE!               ");
        System.out.println("========================================================");
    }
}