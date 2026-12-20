package com.celsooliveira.strategy;

import com.celsooliveira.contracts.ReportStrategy;
import com.celsooliveira.model.School;

import java.io.PrintStream;
import java.util.Objects;

/**
 * Prints one registration count per represented role to the {@link PrintStream}
 * supplied at construction. Counts come from {@link School#countPeopleByRoleUsingStreams()}.
 * Role order is unspecified, and an empty directory produces no output.
 */
public class SummaryReport implements ReportStrategy {

    private final PrintStream out;

    /**
     * Creates a summary report using the supplied output stream.
     *
     * @param out the caller-supplied stream used for report output
     * @throws NullPointerException if {@code out} is null
     */
    public SummaryReport(PrintStream out) {
        this.out = Objects.requireNonNull(out, "Output stream cannot be null");
    }

    /** {@inheritDoc} */
    @Override
    public void generateReport(School school) {
        school.countPeopleByRoleUsingStreams()
                .forEach((role, count) ->
                        out.println(role + ": " + count));
    }
}
