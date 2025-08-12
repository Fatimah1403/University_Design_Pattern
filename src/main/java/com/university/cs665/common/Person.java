package com.university.cs665.common;

public abstract class Person {
    protected String name;
    protected String id;
    protected String email;

    public Person(String name, String id, String email) {
        this.name = name;
        this.id = id;
        this.email = email;
    }
    // Abstract method to be implemented by subclasses
    public abstract String getRole();

    // Common methods for all people
    public void sendQuery(String message) {
        System.out.println("[" + getRole() + "] " + name + " sending query: " + message);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return getRole() + " - Name: " + name + ", ID: " + id;
    }
}
