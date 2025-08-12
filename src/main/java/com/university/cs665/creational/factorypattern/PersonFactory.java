package com.university.cs665.creational.factorypattern;


import com.university.cs665.common.Chairperson;
import com.university.cs665.common.Person;
import com.university.cs665.common.Student;
import com.university.cs665.common.faculty.FullTimeFaculty;
import com.university.cs665.common.faculty.PartTimeFaculty;
import com.university.cs665.common.program.DegreeProgram;
import com.university.cs665.common.program.Program;

/**
 * FactoryPattern implementation
 * This Factory pattern class is responsible for creating different types of Person Objects
 *  based on the type parameter provided.
 *  Design Pattern: Factory Pattern
 *  Purpose: Encapsulate object creation and provide a single point for creating
 *  different types of people in the university system.t
 */
public class PersonFactory {
    // Enum for person types to avoid errors
    public enum PersonType {
        STUDENT,
        FULLTIME_FACULTY,
        PARTTIME_FACULTY,
        CHAIRPERSON
    }

    /**
     * Creates a Person object based on the type specified
     * @param type The type of person to create
     * @param name Person's name
     * @param id Person's ID
     * @param email Person's email
     * @param additionalParams Additional parameters specific to each type
     * @return Person object of the appropriate subclass
     */
    public static Person createPerson(PersonType type, String name, String id,
                               String email, Object... additionalParams) {
        System.out.println("Factory: Creating " + type + " with name: " + name);
        switch (type) {
            case STUDENT:
                // For student, we expect a Program object as additional parameter
                if (additionalParams.length > 0 && additionalParams[0] instanceof Program) {
                    return new Student(name, id, email, (Program) additionalParams[0]);
                } else {
                    // Create with default program if not specified
                    Program defaultProgram = new DegreeProgram("Computer Science", "BS", 4);
                    return new Student(name, id, email, defaultProgram);

                }
             case FULLTIME_FACULTY:
                 FullTimeFaculty fullTime = new FullTimeFaculty(name, id, email);
                 // Check if this faculty should be an advisor
                 if (additionalParams.length > 0) {
                     if ((Boolean) additionalParams[0]) {
                         fullTime.setGradAdvisor(true);
                     }
                     if (additionalParams.length > 1 && (Boolean) additionalParams[1]) {
                         fullTime.setUndergradAdvisor(true);
                     }
                 }
                 return fullTime;
            case PARTTIME_FACULTY:
                return new PartTimeFaculty(name, id, email);
            case CHAIRPERSON:
                return new Chairperson(name, id, email);
            default:
                throw new IllegalArgumentException("Unknown person type: " + type);
        }
    }
    /**
     * Convenience method to create a person with string type
     */
    public static Person createPerson(String typeStr, String name, String id,
                                      String email, Object... additionalParams) {
        try {
            PersonType type = PersonType.valueOf(typeStr.toUpperCase().replace(" ", "_"));
            return createPerson(type, name, id, email, additionalParams);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid person type: " + typeStr);
        }
    }
}
