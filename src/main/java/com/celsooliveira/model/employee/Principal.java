package com.celsooliveira.model.employee;

import com.celsooliveira.model.Role;

/**
 * Represents an {@link Employee} whose work activity is managing the school.
 */
public class Principal extends Employee {

    /**
     * Creates a principal with the supplied name.
     *
     * @param name the employee's initial name
     * @throws com.celsooliveira.exception.InvalidPersonException if the name is null, empty, or whitespace-only
     */
    public Principal(String name) {
        super(name);
    }

    /** {@inheritDoc} */
    @Override
    public void work() {
        System.out.println(getName() + " is managing the school.");
    }

    /** {@inheritDoc} */
    @Override
    public Role getRole() {
        return Role.PRINCIPAL;
    }
}
