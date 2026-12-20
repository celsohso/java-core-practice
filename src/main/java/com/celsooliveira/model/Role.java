package com.celsooliveira.model;

/**
 * Lists the classifications supported by
 * {@link com.celsooliveira.factory.PersonFactory} and used by {@link School}
 * to group registrations. Each value supplies a label for console output.
 */
public enum Role {
    /**
     * Student in the school roster.
     */
    STUDENT("Student"),
    /**
     * Employee with a general staff assignment.
     */
    EMPLOYEE("Employee"),
    /**
     * Staff member responsible for teaching.
     */
    TEACHER("Teacher"),
    /**
     * Staff member responsible for school leadership.
     */
    PRINCIPAL("Principal"),
    /**
     * Staff member responsible for counseling.
     */
    COUNSELOR("Counselor"),
    /**
     * Staff member responsible for cleaning.
     */
    CUSTODIAN("Custodian"),
    /**
     * Staff member responsible for the school library.
     */
    LIBRARIAN("Librarian"),
    /**
     * Staff member responsible for student care.
     */
    NURSE("Nurse"),
    /**
     * Staff member responsible for school administration.
     */
    SCHOOL_ADMIN("School Admin");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Returns the label used in reports and directory output.
     *
     * @return the human-readable role label
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Returns the display label for use when formatting a role as text.
     *
     * @return the same label as {@link #getDisplayName()}
     */
    @Override
    public String toString() {
        return displayName;
    }
}
