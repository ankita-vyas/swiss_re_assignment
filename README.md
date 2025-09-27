# SwissRe - Code Assignment (Application Engineer II)

This is a minimal Java SE Maven project that solves the CSV organizational analysis problem.

## What it does
- Reads a CSV file with columns: `Id,firstName,lastName,salary,managerId`
- Reports managers who earn less than they should (less than 20% above avg direct subordinates)
- Reports managers who earn more than they should (more than 50% above avg direct subordinates)
- Reports employees whose reporting line to the CEO contains more than 4 managers (and by how many)

## Assumptions (documented)
- CSV uses `,` as separator. Empty `managerId` means no manager (CEO).
- Salary is a decimal number (integers in sample). If invalid line -> skipped with warning.
- Manager relationships form a forest with a single CEO (row with empty managerId). If multiple CEOs exist, each is handled independently.
- "Direct subordinates" are only immediate direct reports (not transitive).
- "More than 4 managers between them and the CEO" means chain length (number of managers above) > 4.

## How to build & run
Requirements: Java 17+, Maven 3.x

Build:
```bash
mvn clean package
```

Run (uses sample `data/sample.csv` by default):
```bash
java -jar target/swissre-assignment-1.0-SNAPSHOT.jar data/sample.csv
```
Or provide your own CSV path as first argument.

## Files included
- `src/main/java/com/example/assignment/` : main source files
- `src/test/java/com/example/assignment/` : unit tests (JUnit 5)
- `data/sample.csv` : sample CSV from the assignment PDF
- `README.md` : this file

## Notes for reviewers
- Code is intentionally simple and testable.
- Please see `Assumptions` above if any edge-case behavior is unclear.
