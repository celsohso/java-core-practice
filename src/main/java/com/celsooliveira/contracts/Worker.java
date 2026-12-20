package com.celsooliveira.contracts;

/**
 * Defines the work behavior shared by school employees.
 * Callers can invoke work through this interface while each employee subtype
 * supplies its own role-specific activity.
 */
public interface Worker {
    /**
     * Prints a description of this worker's activity to standard output.
     */
    void work();
}
