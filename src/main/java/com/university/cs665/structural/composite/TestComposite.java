package com.university.cs665.structural.composite;
import com.university.cs665.common.Course;
import com.university.cs665.common.faculty.FullTimeFaculty;
import com.university.cs665.creational.factorypattern.PersonFactory;


public class TestComposite {
    public static void main(String[] args) {
        System.out.println("========================================================");
        System.out.println("          COMPOSITE PATTERN DEMONSTRATION              ");
        System.out.println("========================================================\n");

        // Create some faculty coordinators
        FullTimeFaculty profSmith = (FullTimeFaculty) PersonFactory.createPerson(
                PersonFactory.PersonType.FULLTIME_FACULTY,
                "Dr. Smith",
                "F001",
                "smith@university.edu"
        );

        FullTimeFaculty profJohnson = (FullTimeFaculty) PersonFactory.createPerson(
                PersonFactory.PersonType.FULLTIME_FACULTY,
                "Dr. Johnson",
                "F002",
                "johnson@university.edu"
        );

        System.out.println("Created faculty coordinators\n");

        System.out.println("PART 1: Building Academic Hierarchy");
        System.out.println("=====================================\n");

        // Create root concentration - Computer Science Department
        ConcentrationComposite csDepartment = new ConcentrationComposite(
                "Computer Science Department",
                "Main department containing all CS concentrations"
        );

        // Create main concentrations
        ConcentrationComposite programmingLanguages = new ConcentrationComposite(
                "Programming Languages",
                "Study of various programming paradigms and languages"
        );
        programmingLanguages.setCoordinator(profSmith);

        ConcentrationComposite databases = new ConcentrationComposite(
                "Databases",
                "Database design, implementation, and management"
        );
        databases.setCoordinator(profJohnson);

        // Create sub-concentrations
        ConcentrationComposite objectOriented = new ConcentrationComposite(
                "Object-Oriented Programming",
                "Focus on OOP concepts and languages"
        );

        ConcentrationComposite functional = new ConcentrationComposite(
                "Functional Programming",
                "Study of functional programming paradigms"
        );

        // Create courses (leaf nodes)
        Course java = new Course("CS101", "Java Programming", 30);
        java.setInstructor(profSmith);
        CourseLeaf javaLeaf = new CourseLeaf(java);

        Course cpp = new Course("CS102", "C++ Programming", 25);
        cpp.setInstructor(profSmith);
        CourseLeaf cppLeaf = new CourseLeaf(cpp);

        Course python = new Course("CS103", "Python Programming", 35);
        CourseLeaf pythonLeaf = new CourseLeaf(python);

        Course lisp = new Course("CS201", "Lisp Programming", 20);
        CourseLeaf lispLeaf = new CourseLeaf(lisp);

        Course sql = new Course("CS301", "SQL Fundamentals", 40);
        sql.setInstructor(profJohnson);
        CourseLeaf sqlLeaf = new CourseLeaf(sql);

        Course nosql = new Course("CS302", "NoSQL Databases", 30);
        CourseLeaf nosqlLeaf = new CourseLeaf(nosql);

        System.out.println("\nPART 2: Composing the Hierarchy");
        System.out.println("================================\n");

        // Build the tree structure
        // Add courses to sub-concentrations
        objectOriented.add(javaLeaf);
        objectOriented.add(cppLeaf);
        objectOriented.add(pythonLeaf);

        functional.add(lispLeaf);

        // Add sub-concentrations to main concentration
        programmingLanguages.add(objectOriented);
        programmingLanguages.add(functional);

        // Add courses directly to databases concentration
        databases.add(sqlLeaf);
        databases.add(nosqlLeaf);

        // Add main concentrations to department
        csDepartment.add(programmingLanguages);
        csDepartment.add(databases);

        System.out.println("\nPART 3: Displaying the Complete Hierarchy");
        System.out.println("=========================================\n");

        // Display the entire tree structure
        csDepartment.display("");

        System.out.println("\nPART 4: Demonstrating Composite Operations");
        System.out.println("==========================================\n");

        // Operations work uniformly on both leaves and composites
        System.out.println("Total courses in CS Department: " + csDepartment.getCourseCount());
        System.out.println("Total credits in CS Department: " + csDepartment.getTotalCredits());

        System.out.println("\nTotal courses in Programming Languages: " +
                programmingLanguages.getCourseCount());
        System.out.println("Total credits in Programming Languages: " +
                programmingLanguages.getTotalCredits());

        System.out.println("\nTotal courses in OOP sub-concentration: " +
                objectOriented.getCourseCount());
        System.out.println("Total credits in OOP sub-concentration: " +
                objectOriented.getTotalCredits());

        System.out.println("\nPART 5: HTML Format Output");
        System.out.println("==========================\n");

        // Show formatted output for a concentration
        System.out.println("HTML output for Object-Oriented Programming:");
        System.out.println(objectOriented.format());

        System.out.println("\nPART 6: Dynamic Modification");
        System.out.println("============================\n");

        // Add a new course dynamically
        Course csharp = new Course("CS104", "C# Programming", 30);
        CourseLeaf csharpLeaf = new CourseLeaf(csharp);

        System.out.println("Adding new course to OOP concentration:");
        objectOriented.add(csharpLeaf);

        System.out.println("\nUpdated OOP concentration:");
        objectOriented.display("  ");

        // Remove a course
        System.out.println("\nRemoving a course:");
        objectOriented.remove(pythonLeaf);

        System.out.println("\nFinal OOP concentration:");
        objectOriented.display("  ");

        System.out.println("\n========================================================");
        System.out.println("COMPOSITE PATTERN BENEFITS:");
        System.out.println("1. Uniform treatment of individual courses and groups");
        System.out.println("2. Easy to add new types of components");
        System.out.println("3. Recursive algorithms (like getTotalCredits) are natural");
        System.out.println("4. Client code doesn't need to distinguish leaf vs composite");
        System.out.println("========================================================");
    }
}
