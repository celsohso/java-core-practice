package com.celsooliveira.strategy;

import com.celsooliveira.model.School;
import com.celsooliveira.model.Student;
import com.celsooliveira.model.employee.Teacher;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Captures summary report output in an injected in-memory stream and verifies
 * that each represented role appears once with its count, regardless of order.
 */
public class SummaryReportTest {

    @Test
    void shouldPrintCorrectRoleCounts() {
        // Arrange
        School school = new School();
        school.addPerson(new Student("Larry Page"));
        school.addPerson(new Student("Joseph Sifakis"));
        school.addPerson(new Teacher("Albert Einstein"));

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buffer, false, StandardCharsets.UTF_8);

        SummaryReport report = new SummaryReport(out);

        // Act
        report.generateReport(school);
        out.flush();

        // Assert
        String result = buffer.toString(StandardCharsets.UTF_8);

        Set<String> expected = Set.of(
                "Student: 2",
                "Teacher: 1"
        );

        List<String> actual = result.lines().toList();

        assertEquals(expected, new HashSet<>(actual));
        assertEquals(expected.size(), actual.size());
    }
}
