# JUnit-Sample

Lab 6 - Code Coverage and JUnit 5 Testing.

## Project Structure

- `src/main/java/sample/` - source code
  - `Utils.java` - utility methods (concatWords, computeFactorial, normalizeWord)
  - `Vectors.java` - vector algebra (equal, scalarMultiplication)
- `src/test/java/sample/` - test classes
  - `VectorsJUnit5Test.java` - tests for Vectors class
  - `UtilsJUnit5Test.java` - tests for Utils class
  - `JUnit5TestSuite.java` - test suite

## Requirements

- Java 11+
- Maven

## Run tests

```bash
mvn test
```

## Screenshots

![test_results_with_coverage](screenshots/test_results_with_coverage.png)
