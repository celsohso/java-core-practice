package com.celsooliveira.model.employee;

import com.celsooliveira.model.Role;

/**
 * Represents an {@link Employee} whose work activity is counseling.
 */
public class Counselor extends Employee {

    /**
     * Creates a counselor with the supplied name.
     *
     * @param name the employee's initial name
     * @throws com.celsooliveira.exception.InvalidPersonException if the name is null, empty, or whitespace-only
     */
    public Counselor(String name) {
        super(name);
    }

    /** {@inheritDoc} */
    @Override
    public void work() {
        System.out.println(getName() + " is counseling.");
    }

    /** {@inheritDoc} */
    @Override
    public Role getRole() {
        return Role.COUNSELOR;
    }
}
