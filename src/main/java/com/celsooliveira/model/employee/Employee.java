package com.celsooliveira.model.employee;

import com.celsooliveira.contracts.Worker;
import com.celsooliveira.model.Person;
import com.celsooliveira.model.Role;

/**
 * Represents a general staff member and serves as the base type for specialized
 * staff roles. It implements {@link Worker}, giving all employees a common work
 * operation while subclasses supply role-specific behavior.
 */
public class Employee extends Person implements Worker {

    /**
     * Creates a general employee with the supplied name.
     *
     * @param name the employee's initial name
     * @throws com.celsooliveira.exception.InvalidPersonException if the name is null, empty, or whitespace-only
     */
    public Employee(String name) {
        super(name);
    }

    /** {@inheritDoc} */
    @Override
    public void work() {
        System.out.println(getName() + " is working.");
    }

    /** {@inheritDoc} */
    @Override
    public Role getRole() {
        return Role.EMPLOYEE;
    }
}
