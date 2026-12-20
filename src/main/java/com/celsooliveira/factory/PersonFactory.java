package com.celsooliveira.factory;

import com.celsooliveira.model.Person;
import com.celsooliveira.model.Role;
import com.celsooliveira.model.Student;
import com.celsooliveira.model.employee.*;

/**
 * Simple Factory that maps each {@link Role} to its concrete {@link Person} subtype.
 * Callers can create students and employees through the same entry point and
 * use the returned instances polymorphically as people.
 */
public final class PersonFactory {

    /**
     * Prevents instantiation of this factory class.
     */
    private PersonFactory() {
    }

    /**
     * Creates a new person of the requested role. The selected constructor
     * validates the name through {@link Person#Person(String)}.
     *
     * @param role the non-null role that selects the concrete person type
     * @param name the person's initial name
     * @return a new person of the selected role
     * @throws com.celsooliveira.exception.InvalidPersonException if the name is null, empty, or whitespace-only
     * @throws NullPointerException if {@code role} is null
     */
    public static Person createPerson(Role role, String name) {
        return switch (role) {
            case STUDENT -> new Student(name);
            case EMPLOYEE -> new Employee(name);
            case TEACHER -> new Teacher(name);
            case PRINCIPAL -> new Principal(name);
            case COUNSELOR -> new Counselor(name);
            case CUSTODIAN -> new Custodian(name);
            case LIBRARIAN -> new Librarian(name);
            case NURSE -> new Nurse(name);
            case SCHOOL_ADMIN -> new SchoolAdmin(name);
        };
    }
}
