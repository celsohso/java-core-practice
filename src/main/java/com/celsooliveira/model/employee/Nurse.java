package com.celsooliveira.model.employee;

import com.celsooliveira.model.Role;

/**
 * Represents an {@link Employee} whose work activity is caring for students.
 */
public class Nurse extends Employee {

    /**
     * Creates a nurse with the supplied name.
     *
     * @param name the employee's initial name
     * @throws com.celsooliveira.exception.InvalidPersonException if the name is null, empty, or whitespace-only
     */
    public Nurse(String name) {
        super(name);
    }

    /** {@inheritDoc} */
    @Override
    public void work() {
        System.out.println(getName() + " is taking care of students.");
    }

    /** {@inheritDoc} */
    @Override
    public Role getRole() {
        return Role.NURSE;
    }
}
