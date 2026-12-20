package com.celsooliveira.strategy;

import com.celsooliveira.contracts.ReportStrategy;
import com.celsooliveira.model.Person;
import com.celsooliveira.model.School;

import java.io.PrintStream;
import java.util.Objects;

/**
 * Prints each person's name and role from {@link School#getPeople()} in
 * registration order to the {@link PrintStream} supplied at construction.
 * An empty directory produces no output.
 */
public class DetailedReport implements ReportStrategy {

    private final PrintStream out;

    /**
     * Creates a detailed report using the supplied output stream.
     *
     * @param out the caller-supplied stream used for report output
     * @throws NullPointerException if {@code out} is null
     */
    public DetailedReport(PrintStream out) {
        this.out = Objects.requireNonNull(out, "Output stream cannot be null");
    }

    /** {@inheritDoc} */
    @Override
    public void generateReport(School school) {
        for (Person person : school.getPeople()) {
            out.println(person.getName() + " = " + person.getRole());
        }
    }
}
