package com.university.cs665.common;

import java.util.ArrayList;
import java.util.List;

/**
 * Chairperson concrete class
 */
public class Chairperson extends Person {
    private List<String> notifications;
    private List<Course> teachingCourses;

    public Chairperson(String name, String id, String email) {
        super(name, id, email);
        this.notifications = new ArrayList<>();
        this.teachingCourses = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Chairperson";
    }

    public int getMaxCourses() {
        return 1;
    }

    public void receiveNotification(String message) {
        notifications.add(message);
        System.out.println("CHAIRPERSON NOTIFICATION: " + message);
    }

    public List<String> getNotifications() { return notifications; }
}