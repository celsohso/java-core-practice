# Java Core Practice

![Java 21](https://img.shields.io/badge/Java-21-ED8B00)
![Apache Maven](https://img.shields.io/badge/Build-Apache%20Maven-C71A36?logo=apachemaven&logoColor=white)
[![Java CI](https://github.com/celsohso/java-core-practice/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/celsohso/java-core-practice/actions/workflows/ci.yml)

## Overview

Java Core Practice is an incrementally developed Core Java 21 portfolio project built around an in-memory school
directory. It demonstrates Java fundamentals, object-oriented design, modern language and library features, automated
testing, and Maven build practices in a small console application.

## API Documentation

The complete JavaDoc API documentation is publicly available:

[View JavaDoc API Documentation](https://celsohso.github.io/java-core-practice/)

Documentation is automatically generated and deployed to GitHub Pages
through the GitHub Actions CI/CD pipeline.

## School directory features

- Register students, general employees, and specialized staff such as teachers, nurses, and principals.
- Display separate student and employee rosters in registration order.
- Search by exact, case-sensitive name. Duplicate names resolve to the first registered match, and a missing or null
  query returns an empty `Optional`.
- Produce a detailed report in registration order and a summary with counts for each represented role.
- Reject null, empty, and whitespace-only names during construction and renaming. Registration also rejects null people
  and null roles.

## Technologies and tools

- **Java 21** for the application and standard library.
- **Apache Maven** for compilation, Maven Surefire test execution, and executable JAR packaging.
- **JUnit Jupiter 5.11.4** for unit and parameterized tests, scoped to tests in [pom.xml](pom.xml).
- **JavaDoc** for generated API documentation.

The application has **zero external runtime dependencies**. It uses no Spring Boot, Mockito, Lombok, or database
frameworks.

## Java concepts demonstrated

| Concept                                    | Where it appears                                                                                                                                                                                                                                                                 |
|--------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Abstraction, inheritance, and polymorphism | [Person](src/main/java/com/celsooliveira/model/Person.java) is the common base for [Student](src/main/java/com/celsooliveira/model/Student.java) and [Employee](src/main/java/com/celsooliveira/model/employee/Employee.java). Staff subclasses override role and work behavior. |
| Interfaces and functional interfaces       | [Worker](src/main/java/com/celsooliveira/contracts/Worker.java) defines employee work behavior. [ReportStrategy](src/main/java/com/celsooliveira/contracts/ReportStrategy.java) accepts implementations, lambdas, or method references.                                          |
| Generics and collections                   | [School](src/main/java/com/celsooliveira/model/School.java) stores a `List<Person>`, returns typed rosters, collects distinct roles in a `Set<Role>`, and maps roles to registration totals with `Map<Role, Long>`.                                                              |
| Streams, lambdas, and method references    | `School` filters and maps typed rosters and uses `Collectors.groupingBy(Person::getRole, Collectors.counting())` for role totals. [Main](src/main/java/com/celsooliveira/Main.java) registers its sample entries with `school::addPerson`.                                       |
| Optional and validation                    | Both search implementations return `Optional<Person>`. `Main` handles both outcomes with `ifPresentOrElse`. [InvalidPersonException](src/main/java/com/celsooliveira/exception/InvalidPersonException.java) reports invalid names or registrations.                              |
| Enums and switch expressions               | [Role](src/main/java/com/celsooliveira/model/Role.java) defines supported roles and display labels. The factory uses an exhaustive switch expression to select the concrete type.                                                                                                |

## Design patterns

- **Simple Factory.** [PersonFactory](src/main/java/com/celsooliveira/factory/PersonFactory.java) maps a `Role` and name
  to a concrete `Person`. The caller works with the common type after construction.
- **Strategy.** `School.generateReport` delegates to a caller-supplied
  `ReportStrategy`. [DetailedReport](src/main/java/com/celsooliveira/strategy/DetailedReport.java) formats directory
  entries, while [SummaryReport](src/main/java/com/celsooliveira/strategy/SummaryReport.java) formats registration
  counts.

## SOLID and encapsulation

- **Separation of responsibilities.** `Person` validates names, `School` manages registrations and queries, and the
  report strategies own report formatting.
- **Extension through a contract.** A new report strategy can be passed to `School.generateReport` without editing the
  school class. The small `Worker` interface keeps work behavior specific to employees.
- **Encapsulation and defensive copying.** `Person` keeps its name private and its accessors final. `School.getPeople()`
  uses `List.copyOf` to provide an unmodifiable snapshot in registration order. Later registrations cannot change the
  snapshot, while renaming a shared `Person` remains visible through it.
- **Constructor dependency injection.** Both report strategies accept a `PrintStream`. `Main` supplies `System.out`, and
  report tests supply streams backed by in-memory buffers.

## Architecture

```mermaid
flowchart LR
    Main["Main · console entry point"] -->|creates sample people through| Factory["PersonFactory"]
    Factory -->|creates| Person["Person and staff subtypes"]
    Main -->|registers and queries| School["School · in-memory directory"]
    School -->|holds references to| Person
    Main -->|selects report and supplies System . out| Reports["DetailedReport / SummaryReport"]
    School -->|delegates to| Strategy["ReportStrategy"]
    Reports -.->|implement| Strategy
    Reports -->|read snapshot or role counts from| School
    Reports -->|write to| Output["PrintStream"]
```

## UML class hierarchy

```mermaid
classDiagram
    direction TB
    class Person {
        <<abstract>>
    }
    class Worker {
        <<interface>>
    }
    class ReportStrategy {
        <<interface>>
    }
    Person <|-- Student
    Person <|-- Employee
    Worker <|.. Employee
    Employee <|-- Counselor
    Employee <|-- Custodian
    Employee <|-- Librarian
    Employee <|-- Nurse
    Employee <|-- Principal
    Employee <|-- SchoolAdmin
    Employee <|-- Teacher
    ReportStrategy <|.. DetailedReport
    ReportStrategy <|.. SummaryReport
```

## Project structure

```text
java-core-practice/
├── README.md
├── pom.xml
└── src/
    ├── main/java/com/celsooliveira/
    │   ├── Main.java
    │   ├── contracts/
    │   ├── exception/
    │   ├── factory/
    │   ├── model/
    │   │   └── employee/
    │   └── strategy/
    └── test/java/com/celsooliveira/
        ├── factory/
        ├── model/
        └── strategy/
```

## Prerequisites

- JDK 21.
- Apache Maven available on your `PATH`. Run `mvn -version` to confirm Maven is using JDK 21.

## Build and run

From the repository root, run the following commands. Packaging runs the tests and writes an executable JAR whose
manifest points to `com.celsooliveira.Main`.

```sh
mvn clean package
java -jar target/java-core-practice-1.0-SNAPSHOT.jar
```

## Console output

This excerpt shows both search outcomes from the sample run.

```text
==========================================
Search for: Sergey Brin
==========================================
Sergey Brin - Teacher

==========================================
Search for: John Doe
==========================================
Person not found
```

## Testing strategy

Run `mvn clean test` to execute the **47 passing JUnit test executions** across five test classes.

- **Parameterized contracts.** `@EnumSource` covers every factory role. `@NullAndEmptySource` and `@ValueSource` cover
  invalid construction and rename inputs. `@MethodSource` runs the same search and counting cases against the loop and
  stream implementations.
- **Edge cases and isolation.** Directory tests create a fresh `School` per invocation and cover null registrations and
  roles, null and missing queries, duplicate names, empty results, and snapshot behavior. Person tests verify that
  rejected renames preserve the current name.
- **Test doubles and report output.** A recording strategy verifies one call with the original school instance.
  In-memory streams let the report tests verify detailed registration order and summary counts independently of summary
  line order.

## Generate JavaDoc

```sh
mvn javadoc:javadoc
```

Open `target/reports/apidocs/index.html` after generation.

## Architectural decisions and tradeoffs

| Decision                                                | Tradeoff                                                                                                                                                                     |
|---------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| One ordered in-memory list                              | Preserves registration order and keeps the model simple. Name lookups scan the list, and data is lost when the process exits.                                                |
| Loop and stream implementations for lookup and counting | Makes it easy to compare two Java approaches. The shared contracts require both variants to be maintained and tested together.                                               |
| Enum-backed Simple Factory                              | Keeps role creation centralized and the switch exhaustive. Adding a role requires updating the enum and factory and supplying its concrete representation.                   |
| Caller-supplied report stream                           | Makes output easy to capture and redirect using standard Java. Reports are formatted text, so consumers that need structured data should use the directory queries directly. |

## Scope and limitations

The console runs a scripted demonstration with hard-coded sample data. The project has no interactive input,
persistence, database, or web API. Names are not unique identifiers, and summary report order is unspecified.

## Author

Celso Oliveira
