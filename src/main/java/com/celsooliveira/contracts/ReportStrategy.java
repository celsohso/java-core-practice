package com.celsooliveira.contracts;

import com.celsooliveira.model.School;

/**
 * Functional interface for reporting behavior supplied by the caller to a
 * {@link School}. The strategy can be a named implementation, a lambda, or a
 * method reference.
 */
@FunctionalInterface
public interface ReportStrategy {
    /**
     * Generates a report using this strategy's format and output destination.
     *
     * @param school the school whose directory data is reported
     */
    void generateReport(School school);
}
