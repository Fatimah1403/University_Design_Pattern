package com.university.cs665.behavioural.strategy;


import com.university.cs665.common.Course;
import com.university.cs665.common.Student;
import com.university.cs665.common.program.DegreeProgram;

/**
 * Simple demonstration of Strategy Pattern that works with your Student class
 */
public class SimpleStrategyTest {
    public static void main(String[] args) {
        System.out.println("========================================================");
        System.out.println("           STRATEGY PATTERN DEMONSTRATION              ");
        System.out.println("========================================================\n");

        // Create a student
        DegreeProgram csProgram = new DegreeProgram("Computer Science", "BS", 4);
        Student alice = new Student("Alice Johnson", "S001", "alice@university.edu", csProgram);

        System.out.println("Setting up student transcript...\n");

        // Create courses and complete them with grades
        Course cs101 = new Course("CS101", "Introduction to Programming", 30);
        cs101.setLevel("Undergraduate");
        alice.completeCourse(cs101, "A");

        Course cs201 = new Course("CS201", "Data Structures", 25);
        cs201.setLevel("Undergraduate");
        alice.completeCourse(cs201, "B+");

        Course cs501 = new Course("CS501H", "Advanced Algorithms (Honors)", 20);
        cs501.setLevel("Graduate");
        alice.completeCourse(cs501, "A");

        Course math101 = new Course("MATH101", "Calculus I", 40);
        math101.setLevel("Undergraduate");
        alice.completeCourse(math101, "B");

        Course eng101 = new Course("ENG101", "English Composition", 30);
        eng101.setLevel("Undergraduate");
        alice.completeCourse(eng101, "B-");

        Course pe101 = new Course("PE101", "Physical Education", 50);
        pe101.setLevel("Undergraduate");
        alice.completeCourse(pe101, "P"); // Pass/Fail course

        // Display transcript
        System.out.println(alice.getTranscript());

        // Create GPA Calculator
        GPACalculator calculator = new GPACalculator(alice);

        System.out.println("\n\nDemonstrating Different GPA Calculation Strategies:");
        System.out.println("===================================================");

        // 1. Standard GPA
        System.out.println("\n1. STANDARD GPA STRATEGY");
        calculator.setStrategy(new StandardGPAStrategy());
        double standardGPA = calculator.calculateGPA();

        // 2. Weighted GPA
        System.out.println("\n2. WEIGHTED GPA STRATEGY");
        calculator.setStrategy(new WeightedGPAStrategy());
        double weightedGPA = calculator.calculateGPA();

        // 3. Pass/Fail GPA
        System.out.println("\n3. PASS/FAIL ADJUSTED GPA STRATEGY");
        calculator.setStrategy(new PassFailGPAStrategy());
        double passfailGPA = calculator.calculateGPA();

        // 4. Major GPA
        System.out.println("\n4. MAJOR GPA STRATEGY (CS Courses Only)");
        calculator.setStrategy(new MajorGPAStrategy("CS"));
        double majorGPA = calculator.calculateGPA();

        // Summary
        System.out.println("\n\n========================================================");
        System.out.println("GPA CALCULATION SUMMARY:");
        System.out.println("========================================================");
        System.out.printf("Standard GPA (4.0 scale):        %.2f\n", standardGPA);
        System.out.printf("Weighted GPA (5.0 scale):        %.2f\n", weightedGPA);
        System.out.printf("Pass/Fail Adjusted GPA:          %.2f\n", passfailGPA);
        System.out.printf("Major GPA (CS courses only):     %.2f\n", majorGPA);

        System.out.println("\n========================================================");
        System.out.println("KEY OBSERVATIONS:");
        System.out.println("- Same transcript data, different calculation methods");
        System.out.println("- Strategy pattern allows runtime algorithm selection");
        System.out.println("- Each strategy encapsulates its own calculation logic");
        System.out.println("- Easy to add new strategies without modifying existing code");
        System.out.println("========================================================");
    }



}
