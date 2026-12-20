package com.celsooliveira.model;

import com.celsooliveira.contracts.ReportStrategy;
import com.celsooliveira.exception.InvalidPersonException;
import com.celsooliveira.model.employee.Employee;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Maintains the school directory by holding references to registered {@link Person}
 * instances in a single typed list. It validates registrations, provides lookups
 * and role counts, and delegates report generation to a {@link ReportStrategy}.
 */
public class School {
    private final List<Person> people = new ArrayList<>();

    /**
     * Creates a school with an empty directory.
     */
    public School() {
    }

    /**
     * Takes a defensive copy of the directory in registration order. Later
     * registrations cannot change the snapshot. Its entries still refer to the
     * original people, so a rename is visible through an existing snapshot.
     *
     * @return an unmodifiable list of registered people, empty if none are registered
     */
    public List<Person> getPeople() {
        return List.copyOf(people);
    }

    /**
     * Registers a person at the end of the directory. Repeated names and repeated
     * registrations of the same instance are allowed. Registration requires a
     * non-null {@link Person#getRole() role}.
     *
     * @param person the person to register
     * @throws InvalidPersonException if the person or its role is null, or its name
     *                                is null, empty, or whitespace-only
     */
    public void addPerson(Person person) {
        if (person == null) {
            throw new InvalidPersonException("Person cannot be null");
        }

        if (person.getRole() == null) {
            throw new InvalidPersonException("Person role cannot be null");
        }

        if (person.getName() == null || person.getName().isBlank()) {
            throw new InvalidPersonException(("Person name cannot be null or blank"));
        }
        people.add(person);
    }

    /**
     * Prints each registered person's name and role to standard output in registration
     * order. An empty directory produces no output.
     */
    public void printPeople() {
        for (Person p : people) {
            System.out.println(p.getName() + " = " + p.getRole());
        }
    }

    /**
     * Searches by exact, case-sensitive name using a loop. When names are
     * duplicated, the earliest registration wins.
     *
     * @param name the exact name to match, or null to return no match
     * @return the first match in registration order, or an empty optional if none matches
     */
    public Optional<Person> findPersonByName(String name) {
        for (Person p : people) {
            if (p.getName().equals(name)) {
                return Optional.of(p);
            }
        }

        return Optional.empty();
    }

    /**
     * Applies the same lookup contract as {@link #findPersonByName(String)}
     * using a stream.
     *
     * @param name the exact, case-sensitive name to match, or null to return no match
     * @return the first match in registration order, or an empty optional if none matches
     */
    public Optional<Person> findPersonByNameUsingStreams(String name) {
        return people.stream()
                .filter(p -> p.getName().equals(name))
                .findFirst();
    }

    /**
     * Collects the distinct roles represented in the directory.
     *
     * @return an unordered set of registered roles, empty if the directory is empty
     */
    public Set<Role> getRoles() {
        Set<Role> roles = new HashSet<>();
        for (Person p : people) {
            roles.add(p.getRole());
        }
        return roles;
    }

    /**
     * Counts registrations per role using a loop. Each registration contributes to
     * its person's role count.
     *
     * @return a map of represented roles to {@link Long} counts, empty if there are no registrations
     */
    public Map<Role, Long> countPeopleByRole() {
        Map<Role, Long> roleCounts = new HashMap<>();

        for (Person p : people) {
            Role role = p.getRole();

            roleCounts.put(
                    role,
                    roleCounts.getOrDefault(role, 0L) + 1L
            );
        }

        return roleCounts;
    }

    /**
     * Groups registrations by {@link Person#getRole()} and uses a downstream
     * counting collector to total each group.
     *
     * @return a map of represented roles to {@link Long} counts, empty if there are no registrations
     */
    public Map<Role, Long> countPeopleByRoleUsingStreams() {
        return people.stream()
                .collect(Collectors.groupingBy(
                        Person::getRole,
                        Collectors.counting()
                ));
    }

    /**
     * Filters registrations by the {@link Student} type and maps them to a typed list.
     *
     * @return an unmodifiable list of matching references in registration order, empty if none match
     */
    public List<Student> getStudents() {
        return people.stream()
                .filter(p -> p instanceof Student)
                .map(p -> (Student) p)
                .toList();
    }

    /**
     * Filters registrations by the {@link Employee} type, including subclasses, and
     * maps them to a typed list.
     *
     * @return an unmodifiable list of matching references in registration order, empty if none match
     */
    public List<Employee> getEmployees() {
        return people.stream()
                .filter(p -> p instanceof Employee)
                .map(p -> (Employee) p)
                .toList();
    }

    /**
     * Invokes the supplied strategy with this school. Passing the strategy as a
     * method argument injects the reporting behavior without a framework.
     *
     * @param reportStrategy the strategy that determines how to generate the report
     * @throws NullPointerException if {@code reportStrategy} is null
     */
    public void generateReport(ReportStrategy reportStrategy) {
        reportStrategy.generateReport(this);
    }
}
