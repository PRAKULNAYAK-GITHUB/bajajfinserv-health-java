# Webhook Challenge Application

## Overview
This is a Spring Boot application built for a hiring challenge that demonstrates automated webhook interaction and SQL problem-solving capabilities. The application runs a CommandLineRunner on startup that:
1. Generates a webhook by making a POST request to an external API
2. Solves a SQL problem based on registration number parity
3. Submits the SQL solution to the generated webhook URL with JWT authentication

## Recent Changes
- **2025-11-11**: Initial project setup
  - Created Spring Boot application with Maven
  - Implemented CommandLineRunner for startup execution
  - Configured RestTemplate for HTTP communication
  - Built and tested application successfully
  - Generated final JAR file for submission

## Project Architecture

### Technology Stack
- Java 17
- Spring Boot 3.2.0
- Maven for dependency management
- RestTemplate for HTTP client

### Project Structure
```
src/main/java/com/hiring/webhook/
├── WebhookApplication.java          # Main Spring Boot application
├── StartupRunner.java                # CommandLineRunner implementation
├── config/
│   └── RestTemplateConfig.java      # RestTemplate bean configuration
└── dto/
    ├── WebhookRequest.java          # DTO for webhook generation request
    ├── WebhookResponse.java         # DTO for webhook generation response
    └── SolutionRequest.java         # DTO for solution submission
```

### SQL Solution
The application solves the problem of counting younger employees in the same department for each employee. The SQL query uses:
- Self-join on EMPLOYEE table to compare ages within departments
- JOIN with DEPARTMENT table to get department names
- LEFT JOIN to count younger employees (DOB > current employee's DOB)
- GROUP BY to aggregate counts per employee
- ORDER BY EMP_ID DESC for descending employee ID ordering

## Configuration
User details and API endpoints are configured in `src/main/resources/application.properties`:
- `app.user.name`: Name for webhook generation
- `app.user.regNo`: Registration number (determines SQL question type)
- `app.user.email`: Email for webhook generation
- `app.api.base-url`: Base URL for the hiring API

## Running the Application

### Via Workflow
The application is configured to run automatically via the `run-webhook-app` workflow which executes the JAR file.

### Via Command Line
```bash
java -jar target/webhook-challenge.jar
```

### Building from Source
```bash
mvn clean package
```

## Deployment
The final JAR file is located at `target/webhook-challenge.jar` and can be submitted for the hiring challenge.

## User Preferences
- No specific coding style preferences documented yet
- Project uses standard Java/Spring Boot conventions
