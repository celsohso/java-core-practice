package com.celsooliveira.model.employee;

import com.celsooliveira.model.Role;

/**
 * Represents an {@link Employee} whose work activity is coordinating the school.
 */
public class SchoolAdmin extends Employee {

    /**
     * Creates a school administrator with the supplied name.
     *
     * @param name the employee's initial name
     * @throws com.celsooliveira.exception.InvalidPersonException if the name is null, empty, or whitespace-only
     */
    public SchoolAdmin(String name) {
        super(name);
    }

    /** {@inheritDoc} */
    @Override
    public void work() {
        System.out.println(getName() + " is coordinating the school.");
    }

    /** {@inheritDoc} */
    @Override
    public Role getRole() {
        return Role.SCHOOL_ADMIN;
    }
}
