package com.celsooliveira;

import com.celsooliveira.exception.InvalidPersonException;
import com.celsooliveira.factory.PersonFactory;
import com.celsooliveira.model.Person;
import com.celsooliveira.model.Role;
import com.celsooliveira.model.School;
import com.celsooliveira.strategy.DetailedReport;
import com.celsooliveira.strategy.SummaryReport;

import java.util.List;
import java.util.Optional;

/**
 * Console entry point that assembles a sample {@link School} and demonstrates
 * directory views, name lookup, reporting strategies, and name validation.
 */
public final class Main {

    /**
     * Prevents instantiation of the application entry point.
     */
    private Main() {
    }

    /**
     * Runs the sample directory workflow, including successful and unsuccessful
     * name lookups and a student creation attempt rejected for an invalid name.
     *
     * @param args command-line arguments, which are ignored
     */
    public static void main(String[] args) {

        School school = createSchool();

        displayDirectory(school);

        searchPerson(school, "Sergey Brin");
        searchPerson(school, "John Doe");

        generateReports(school);

        demonstrateValidation();
    }

    /**
     * Builds the sample directory through {@link PersonFactory} and registers the
     * resulting people through a reference to {@link School#addPerson(Person)}.
     *
     * @return the populated sample school
     */
    private static School createSchool() {
        School school = new School();

        List<Person> people = List.of(
                PersonFactory.createPerson(Role.STUDENT, "Larry Page"),
                PersonFactory.createPerson(Role.STUDENT, "Joseph Sifakis"),
                PersonFactory.createPerson(Role.TEACHER, "Albert Einstein"),
                PersonFactory.createPerson(Role.TEACHER, "Sergey Brin"),
                PersonFactory.createPerson(Role.COUNSELOR, "Tim Berners-Lee"),
                PersonFactory.createPerson(Role.LIBRARIAN, "Ada Lovelace"),
                PersonFactory.createPerson(Role.NURSE, "Grace Hopper"),
                PersonFactory.createPerson(Role.PRINCIPAL, "Alan Turing"),
                PersonFactory.createPerson(Role.EMPLOYEE, "Dennis Ritchie"),
                PersonFactory.createPerson(Role.SCHOOL_ADMIN, "Nora Volkow"),
                PersonFactory.createPerson(Role.SCHOOL_ADMIN, "Peter Higgs"),
                PersonFactory.createPerson(Role.CUSTODIAN, "Sam Rivera")
        );

        people.forEach(school::addPerson);

        return school;
    }

    /**
     * Prints separate student and employee lists, mapping each entry to its name
     * through a reference to {@link Person#getName()}.
     *
     * @param school the school whose directory is printed
     */
    private static void displayDirectory(School school) {
        printSection("School Directory");

        System.out.println("Student");

        school.getStudents().stream()
                .map(Person::getName)
                .forEach(System.out::println);

        System.out.println("\nEmployees");

        school.getEmployees().stream()
                .map(Person::getName)
                .forEach(System.out::println);
    }

    /**
     * Prints the name and role of the first match or a message when the lookup
     * returns an empty {@link Optional}.
     *
     * @param school the directory to search
     * @param name   the exact name to match
     */
    private static void searchPerson(School school, String name) {
        printSection("Search for: " + name);

        school.findPersonByNameUsingStreams(name)
                .ifPresentOrElse(
                        person -> System.out.println(person.getName() + " - " + person.getRole()),
                        () -> System.out.println("Person not found")
                );
    }

    /**
     * Prints the rejection reason when the factory attempts to create a student
     * with an empty name.
     */
    private static void demonstrateValidation() {
        printSection("Name Validation at Construction");

        try {
            PersonFactory.createPerson(Role.STUDENT, "");
        } catch (InvalidPersonException e) {
            System.out.println("Student creation rejected: " + e.getMessage());
        }
    }

    /**
     * Supplies the summary and detailed strategies to the same school in turn to
     * print role totals and individual entries to the console stream supplied
     * to each strategy's constructor.
     *
     * @param school the school to report on
     */
    private static void generateReports(School school) {
        printSection("Summary Report");
        school.generateReport(new SummaryReport(System.out));

        printSection("Detailed Report");
        school.generateReport(new DetailedReport(System.out));
    }

    private static void printSection(String title) {
        System.out.println("\n==========================================");
        System.out.println(title);
        System.out.println("==========================================");
    }
}
