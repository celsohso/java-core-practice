package com.celsooliveira.model;

import com.celsooliveira.contracts.ReportStrategy;
import com.celsooliveira.exception.InvalidPersonException;
import com.celsooliveira.model.employee.Employee;
import com.celsooliveira.model.employee.Nurse;
import com.celsooliveira.model.employee.Teacher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Verifies registration validation, typed rosters, directory snapshots, and
 * report delegation. The parameterized tests apply the same cases to both the
 * loop and stream implementations, covering missing and null queries, duplicate
 * names, and empty role counts.
 */
public class SchoolTest {

    private School school;

    /**
     * Creates a fresh directory before each test so that registrations are isolated
     * to the test that added them.
     */
    @BeforeEach
    void setup() {
        school = new School();
    }

    @Test
    void shouldRejectPersonWithNullRole() {
        // Arrange
        Person person = new Person("Test Person") {
            @Override
            public Role getRole() {
                return null;
            }
        };

        // Act and Assert
        assertThrows(InvalidPersonException.class,
                () -> school.addPerson(person));
    }

    @Test
    void shouldAddStudent() {
        // Arrange
        Student student = new Student("Larry Page");

        // Act
        school.addPerson(student);

        // Assert
        assertEquals(1, school.getStudents().size());

    }

    @Test
    void shouldRejectNullPerson() {
        // Arrange

        // Act and Assert
        assertThrows(InvalidPersonException.class,
                () -> school.addPerson(null));

    }

    @ParameterizedTest
    @MethodSource("searchMethods")
    void shouldFindPersonByName(
            BiFunction<School, String, Optional<Person>> search) {
        // Arrange
        Student student = new Student("Larry Page");
        school.addPerson(student);

        // Act
        Optional<Person> result = search.apply(school, "Larry Page");

        // Assert
        assertTrue(result.isPresent());
        assertSame(student, result.get());
    }

    @ParameterizedTest
    @MethodSource("searchMethods")
    void shouldReturnEmptyWhenPersonNotFound(
            BiFunction<School, String, Optional<Person>> search) {
        // Arrange
        school.addPerson(new Student("Larry Page"));

        // Act
        Optional<Person> result = search.apply(school, "John Doe");

        // Assert
        assertTrue(result.isEmpty());
    }

    @ParameterizedTest
    @MethodSource("searchMethods")
    void shouldReturnEmptyWhenSchoolHasNoPeople(
            BiFunction<School, String, Optional<Person>> search) {
        // Arrange
        // School is already empty because of @BeforeEach.

        // Act
        Optional<Person> result = search.apply(school, "Larry Page");

        // Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnOnlyStudents() {
        // Arrange

        school.addPerson(new Student("Larry Page"));
        school.addPerson(new Student("Joseph Sifakis"));
        school.addPerson(new Teacher("Albert Einstein"));

        // Act
        List<Student> students = school.getStudents();

        // Assert
        assertEquals(2, students.size());
        assertEquals("Larry Page", students.get(0).getName());
        assertEquals("Joseph Sifakis", students.get(1).getName());
    }

    @ParameterizedTest
    @MethodSource("searchMethods")
    void shouldReturnFirstPersonWhenNamesAreDuplicated(
            BiFunction<School, String, Optional<Person>> search) {
        // Arrange
        Person first = new Student("Alex Smith");
        Person second = new Teacher("Alex Smith");

        school.addPerson(first);
        school.addPerson(second);

        // Act
        Optional<Person> result = search.apply(school, "Alex Smith");

        // Assert
        assertTrue(result.isPresent());
        assertSame(first, result.get());
    }

    @Test
    void shouldReturnOnlyEmployees() {
        // Arrange

        school.addPerson(new Student("Larry Page"));
        school.addPerson(new Teacher("Albert Einstein"));
        school.addPerson(new Nurse("Grace Hopper"));

        // Act
        List<Employee> employees = school.getEmployees();

        // Assert
        assertEquals(2, employees.size());
        assertEquals(Role.TEACHER, employees.get(0).getRole());
        assertEquals(Role.NURSE, employees.get(1).getRole());
    }

    @ParameterizedTest
    @MethodSource("countingMethods")
    void shouldCountPeopleByRole(
            Function<School, Map<Role, Long>> count) {
        // Arrange
        school.addPerson(new Student("Larry Page"));
        school.addPerson(new Student("Joseph Sifakis"));
        school.addPerson(new Teacher("Albert Einstein"));
        school.addPerson(new Nurse("Grace Hopper"));

        // Act
        Map<Role, Long> counts = count.apply(school);

        // Assert
        assertEquals(2L, counts.get(Role.STUDENT));
        assertEquals(1L, counts.get(Role.TEACHER));
        assertEquals(1L, counts.get(Role.NURSE));
        assertEquals(3, counts.size());
    }

    @ParameterizedTest
    @MethodSource("countingMethods")
    void shouldReturnEmptyRoleCountsWhenSchoolIsEmpty(
            Function<School, Map<Role, Long>> count) {
        // Arrange
        // School is already empty because of @BeforeEach.

        // Act
        Map<Role, Long> counts = count.apply(school);

        // Assert
        assertTrue(counts.isEmpty());
    }

    @Test
    void shouldReturnUnmodifiablePeopleList() {
        // Arrange
        school.addPerson(new Student("Larry Page"));

        // Act
        List<Person> people = school.getPeople();

        // Assert
        assertThrows(UnsupportedOperationException.class,
                () -> people.add(new Student("Joseph Sifakis")));

        assertEquals(1, school.getPeople().size());
    }

    @Test
    void shouldReturnIndependentPeopleSnapshot() {
        // Arrange
        school.addPerson(new Student("Larry Page"));
        List<Person> snapshot = school.getPeople();

        // Act
        school.addPerson(new Student("Joseph Sifakis"));

        // Assert
        assertEquals(1, snapshot.size());
        assertEquals(2, school.getPeople().size());
    }

    @ParameterizedTest
    @MethodSource("searchMethods")
    void shouldReturnEmptyWhenSearchNameIsNull(
            BiFunction<School, String, Optional<Person>> search) {
        // Arrange
        school.addPerson(new Student("Larry Page"));

        // Act
        Optional<Person> result = search.apply(school, null);

        // Assert
        assertTrue(result.isEmpty());
    }

    /**
     * Uses a recording strategy to verify one call with the same school instance.
     */
    @Test
    void shouldDelegateReportGenerationToStrategy() {
        // Arrange
        List<School> receivedSchools = new ArrayList<>();

        ReportStrategy strategy = receivedSchools::add;

        // Act
        school.generateReport(strategy);

        // Assert
        assertEquals(1, receivedSchools.size());
        assertSame(school, receivedSchools.getFirst());
    }

    /**
     * {@return both search implementations for the shared lookup cases}
     */
    static Stream<BiFunction<School, String, Optional<Person>>> searchMethods() {
        return Stream.of(
                School::findPersonByName,
                School::findPersonByNameUsingStreams
        );
    }

    /**
     * {@return both counting implementations for the shared role-count cases}
     */
    static Stream<Function<School, Map<Role, Long>>> countingMethods() {
        return Stream.of(
                School::countPeopleByRole,
                School::countPeopleByRoleUsingStreams
        );
    }
}

