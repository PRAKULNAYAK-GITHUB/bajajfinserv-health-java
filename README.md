# Webhook Challenge Application

A Spring Boot application that automates webhook generation, SQL problem-solving, and solution submission for a hiring challenge.

## Features

- **Automated Workflow**: Runs on application startup without requiring any controller endpoints
- **Webhook Generation**: Sends POST request to generate webhook and receive JWT token
- **SQL Problem Solver**: Determines question type based on registration number and provides SQL solution
- **JWT Authentication**: Uses access token for secure solution submission
- **RESTful Communication**: Uses RestTemplate for HTTP POST requests

## Problem Statement

The application solves a SQL problem that calculates the number of employees younger than each employee, grouped by their respective departments. The output includes:
- Employee ID, First Name, Last Name
- Department Name
- Count of younger employees in the same department
- Results ordered by Employee ID in descending order

## Technologies Used

- **Java**: 17
- **Spring Boot**: 3.2.0
- **Maven**: For build and dependency management
- **Jackson**: For JSON processing
- **RestTemplate**: For HTTP client communication

## Project Structure

```
webhook-challenge/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/hiring/webhook/
│       │       ├── WebhookApplication.java
│       │       ├── StartupRunner.java
│       │       ├── config/
│       │       │   └── RestTemplateConfig.java
│       │       └── dto/
│       │           ├── WebhookRequest.java
│       │           ├── WebhookResponse.java
│       │           └── SolutionRequest.java
│       └── resources/
│           └── application.properties
├── pom.xml
└── target/
    └── webhook-challenge.jar
```

## Configuration

Edit `src/main/resources/application.properties` to configure:

```properties
app.user.name=Your Name
app.user.regNo=Your Registration Number
app.user.email=your.email@example.com
app.api.base-url=https://bfhldevapigw.healthrx.co.in/hiring
```

## Building the Application

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Build Command
```bash
mvn clean package
```

This will create `webhook-challenge.jar` in the `target/` directory.

## Running the Application

### Option 1: Run the JAR file
```bash
java -jar target/webhook-challenge.jar
```

### Option 2: Run with Maven
```bash
mvn spring-boot:run
```

## How It Works

1. **On Startup**: Application triggers `StartupRunner` (CommandLineRunner)
2. **Step 1**: Sends POST request to generate webhook
   - Endpoint: `/generateWebhook/JAVA`
   - Receives webhook URL and access token
3. **Step 2**: Determines SQL question type
   - Odd registration number → Question 1
   - Even registration number → Question 2
4. **Step 3**: Constructs SQL solution query
5. **Step 4**: Submits solution to webhook URL
   - Uses JWT token in Authorization header
   - Sends final SQL query in request body

## SQL Solution

The application generates a SQL query that:
- Joins EMPLOYEE with DEPARTMENT tables
- Uses self-join to compare employee ages within departments
- Counts employees with DOB > current employee's DOB (younger)
- Groups results by employee
- Orders by Employee ID descending

## Download Links

- **GitHub Repository**: [Your GitHub Repo URL]
- **JAR File (Direct Download)**: [Raw GitHub Link to JAR]

## API Endpoints Used

1. **Generate Webhook**
   - `POST https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA`
   - Body: `{"name": "...", "regNo": "...", "email": "..."}`

2. **Submit Solution**
   - `POST https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA`
   - Headers: `Authorization: <accessToken>`
   - Body: `{"finalQuery": "SQL_QUERY_HERE"}`

## License

This project is created for a hiring challenge assessment.

## Author

John Doe (john@example.com)
