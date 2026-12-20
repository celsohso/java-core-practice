package com.celsooliveira.strategy;

import com.celsooliveira.model.School;
import com.celsooliveira.model.Student;
import com.celsooliveira.model.employee.Teacher;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Captures detailed report output in an injected in-memory stream and verifies
 * that each name and role appears in registration order.
 */
public class DetailedReportTest {

    @Test
    void shouldPrintPeopleInRegistrationOrder() {
        // Arrange
        School school = new School();
        school.addPerson(new Student("Larry Page"));
        school.addPerson(new Teacher("Albert Einstein"));

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buffer, false, StandardCharsets.UTF_8);

        DetailedReport report = new DetailedReport(out);

        // Act
        report.generateReport(school);
        out.flush();

        // Assert
        String result = buffer.toString(StandardCharsets.UTF_8);

        List<String> expected = List.of(
                "Larry Page = Student",
                "Albert Einstein = Teacher"
        );

        assertEquals(expected, result.lines().toList());
    }
}
