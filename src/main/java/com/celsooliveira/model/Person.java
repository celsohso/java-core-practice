package com.celsooliveira.model;

import com.celsooliveira.exception.InvalidPersonException;

/**
 * Base type for people in a school directory. An abstract class shares mutable
 * name state and its accessors while requiring each concrete subtype to supply
 * a {@link Role}. This lets {@link School} manage students and employees
 * through the same {@code Person} type. The constructor and the final
 * {@link #setName(String)} enforce the same validation rule. Both name accessors
 * are final so subclasses share the same name contract.
 */
public abstract class Person {
    private String name;

    /**
     * Initializes the name shared by all person subtypes.
     *
     * @param name the initial name
     * @throws InvalidPersonException if the name is null, empty, or whitespace-only
     */
    public Person(String name) {
        validateName(name);
        this.name = name;
    }

    /**
     * {@return the current, non-blank name used for directory display and lookup}
     */
    public final String getName() {
        return name;
    }

    /**
     * Changes the name observed by any directory that holds this person.
     * If validation fails, the current name is retained.
     *
     * @param name the new name
     * @throws InvalidPersonException if the name is null, empty, or whitespace-only
     */
    public final void setName(String name) {
        validateName(name);
        this.name = name;
    }

    /**
     * Returns the role associated with this person.
     *
     * Subclasses must return a stable, non-null role. The directory uses it to
     * group and count registrations.
     *
     * @return the non-null role of this person
     */
    public abstract Role getRole();

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidPersonException(
                    "Person name cannot be null or blank");
        }
    }
}
