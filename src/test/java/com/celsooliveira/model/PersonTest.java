package com.celsooliveira.model;

import com.celsooliveira.exception.InvalidPersonException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Verifies person name validation through {@link Student} construction and name
 * changes. Each invocation exercises its own inputs and verifies the applicable
 * outcome, including successful renames and preservation of the name on failure.
 */
public class PersonTest {

    /**
     * Verifies that construction rejects each invalid input without creating a student.
     *
     * @param name a null, empty, or whitespace-only name from the parameter sources
     */
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   ", "\t", "\n"})
    void shouldRejectInvalidName(String name) {
        // Act and Assert
        assertThrows(InvalidPersonException.class,
                () -> new Student(name));
    }

    /**
     * Verifies that renaming rejects each invalid input and preserves the original name.
     *
     * @param name a null, empty, or whitespace-only name from the parameter sources
     */
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   ", "\t", "\n"})
    void shouldRejectSettingInvalidName(String name) {
        // Arrange
        Student student = new Student("Larry Page");

        // Act and Assert
        assertThrows(InvalidPersonException.class,
                () -> student.setName(name));

        assertEquals("Larry Page", student.getName());
    }

    @Test
    void shouldUpdatePersonName() {
        // Arrange
        Student student = new Student("Larry Page");

        // Act
        student.setName("Joseph Sifakis");

        // Assert
        assertEquals("Joseph Sifakis", student.getName());
    }
}
