package com.university.cs665.structural.composite;

/**
 * Component Interface for Composite Pattern
 * Design Pattern: Composite Pattern
 * Role: Component
 * This interface defines common operations for both leaf (Course)
 *  and composite (Concentration) objects in the academic hierarchy.
 *
 */
public interface AcademicComponent {
    /**
     * Get the name of the component
     */
    String getName();

    /**
     * Get formatted HTML representation
     */
    String format();

    /**
     * Get total number of credits
     */
    int getTotalCredits();

    /**
     * Get total number of courses
     */
    int getCourseCount();
    /**
     * Display the component with proper indentation
     * @param indent The indentation level
     */
    void display(String indent);

    /**
     * Add a component (only valid for composites)
     * @param component The component to add
     * @throws UnsupportedOperationException for leaf nodes
     */
    default void add(AcademicComponent component) {
        throw new UnsupportedOperationException("Cannot add to a leaf component");
    }

    /**
     * Remove a component (only valid for composites)
     * @param component The component to remove
     * @throws UnsupportedOperationException for leaf nodes
     */
    default void remove(AcademicComponent component) {
        throw new UnsupportedOperationException("Cannot remove from a leaf component");
    }

    /**
     * Get child component at index (only valid for composites)
     * @param index The index of the child
     * @return The child component
     * @throws UnsupportedOperationException for leaf nodes
     */
    default AcademicComponent getChild(int index) {
        throw new UnsupportedOperationException("Leaf component has no children");
    }

}
