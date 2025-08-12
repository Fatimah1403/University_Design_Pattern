package com.university.cs665.common.program;

/**
 * CertificateProgram class
 */
public class CertificateProgram extends Program {
    private String concentration;
    private final int requiredCourses = 4;

    public CertificateProgram(String name, String concentration) {
        super(name, "Certificate");
        this.concentration = concentration;
    }

    @Override
    public String getRequirements() {
        return String.format("certificate in %s: %d courses required",
                concentration, requiredCourses);
    }
    public boolean isComplete(int completedCourses) {
        return completedCourses >= requiredCourses;
    }
}