package com.celsooliveira.model.employee;

import com.celsooliveira.model.Role;

/**
 * Represents an {@link Employee} whose work activity is organizing books.
 */
public class Librarian extends Employee {

    /**
     * Creates a librarian with the supplied name.
     *
     * @param name the employee's initial name
     * @throws com.celsooliveira.exception.InvalidPersonException if the name is null, empty, or whitespace-only
     */
    public Librarian(String name) {
        super(name);
    }

    /** {@inheritDoc} */
    @Override
    public void work() {
        System.out.println(getName() + " is organizing books.");
    }

    /** {@inheritDoc} */
    @Override
    public Role getRole() {
        return Role.LIBRARIAN;
    }
}
