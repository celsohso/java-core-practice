package com.celsooliveira.model;

/**
 * Represents a {@link Person} registered in the student roster with
 * {@link Role#STUDENT} and a student-specific study activity.
 */
public class Student extends Person {

    /**
     * Creates a student with the supplied name.
     *
     * @param name the student's initial name
     * @throws com.celsooliveira.exception.InvalidPersonException if the name is null, empty, or whitespace-only
     */
    public Student(String name) {
        super(name);
    }

    /**
     * Prints a study activity message for this student to standard output.
     */
    public void study() {
        System.out.println(getName() + " is studying.");
    }

    /** {@inheritDoc} */
    @Override
    public Role getRole() {
        return Role.STUDENT;
    }
}
