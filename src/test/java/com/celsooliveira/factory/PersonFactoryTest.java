package com.celsooliveira.factory;

import com.celsooliveira.model.Person;
import com.celsooliveira.model.Role;
import com.celsooliveira.model.employee.Teacher;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

/**
 * Verifies that {@link PersonFactory} creates a {@link Teacher} for the teacher role
 * and preserves the supplied name and requested role for every supported role.
 * Each test invocation uses newly constructed data.
 */
public class PersonFactoryTest {

    @Test
    void shouldCreateTeacher() {
        // Arrange
        String name = "Albert Einstein";

        // Act
        Person person = PersonFactory.createPerson(Role.TEACHER, name);

        // Assert
        assertInstanceOf(Teacher.class, person);
        assertEquals(name, person.getName());
        assertEquals(Role.TEACHER, person.getRole());
    }

    /**
     * Exercises the shared factory contract once for each {@link Role} constant
     * supplied by {@link EnumSource}, so every factory branch is covered.
     *
     * @param role the role to pass to the factory
     */
    @ParameterizedTest
    @EnumSource(Role.class)
    void shouldCreatePersonWithCorrectRole(Role role) {
        // Arrange
        String name = "Test Person";

        // Act
        Person person = PersonFactory.createPerson(role, name);

        // Assert
        assertEquals(role, person.getRole());
        assertEquals(name, person.getName());
    }
}
