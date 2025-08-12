package com.university.cs665.common.faculty;

import com.university.cs665.common.Concentration;

import java.util.ArrayList;
import java.util.List;

/**
 * FullTimeFaculty class
 */
 public class FullTimeFaculty extends Faculty {
    private boolean isGradAdvisor;
    private boolean isUndergradAdvisor;

    private List<Concentration> coordinatingConcentrations;

    public FullTimeFaculty(String name, String id, String email) {
        super(name, id, email);
        this.coordinatingConcentrations = new ArrayList<>();
    }

    @Override
    public  int getMaxCourses() {
        return 3;
    }
    @Override
    public String getRole() {
        String role = "Full Time Faculty";
        if (isGradAdvisor) role += " (Grad Advisor)";
        if (isUndergradAdvisor) role += " (Undergrad Advisor)";
        return role;
    }

    public boolean isGradAdvisor() { return isGradAdvisor; }
    public void setGradAdvisor(boolean gradAdvisor) { isGradAdvisor = gradAdvisor; }
    public boolean isUndergradAdvisor() { return isUndergradAdvisor; }
    public void setUndergradAdvisor(boolean undergradAdvisor) { isUndergradAdvisor = undergradAdvisor; }
}