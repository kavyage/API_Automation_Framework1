This project is a Java-based test/service client built with Gradle.
It provides HTTP API clients and test utilities to interact with enpoints.

# Quick start

1. Ensure Java is installed.
2. From Windows PowerShell or CMD run:
    - `.\gradlew.bat build` to build
    - `.\gradlew.bat test` to run tests
3. Open the project in java IDEA and run tests or application classes as usual.

# Framework tech stack:

Java, Gradle, Serenitybdd, Cucumber, Rest-Assured,

# structure and Code details

* src/test/java/api - sample API endpoint classes and request/response handlers
* src/test/java/core - classes for API interaction and utilities
* src/test/java/dto - authentication and data transfer objects
* src/test/java/runners - Cucumber test runners
* src/test/java/steps - Step definitions for Cucumber scenarios
* src/test/java/serenitysteps - Serenity step libraries for reusable actions
* src/test/java/stepsdefinitions - Additional step definitions for sample scenarios
* src/test/java/utils - Utility classes for common functions for config, excel, fileops, hooks, json, sample data
  processing,
* src/test/resources - Configuration files and test data
* src/test/java/features - Cucumber feature files
* target/site/serenity/ - for reports
* build.gradle - Gradle build file with dependencies and tasks        
