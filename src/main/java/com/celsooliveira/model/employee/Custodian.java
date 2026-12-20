package com.celsooliveira.model.employee;

import com.celsooliveira.model.Role;

/**
 * Represents an {@link Employee} whose work activity is cleaning.
 */
public class Custodian extends Employee {

    /**
     * Creates a custodian with the supplied name.
     *
     * @param name the employee's initial name
     * @throws com.celsooliveira.exception.InvalidPersonException if the name is null, empty, or whitespace-only
     */
    public Custodian(String name) {
        super(name);
    }

    /** {@inheritDoc} */
    @Override
    public void work() {
        System.out.println(getName() + " is cleaning.");
    }

    /** {@inheritDoc} */
    @Override
    public Role getRole() {
        return Role.CUSTODIAN;
    }
}

