# Spring Boot Testcontainers Demo 🚀

A modern Spring Boot 3.2 application demonstrating Testcontainers for integration testing with a PostgreSQL database, featuring comprehensive test coverage including unit, component, and integration tests. The project includes JaCoCo for code coverage reports and is configured with Maven toolchains for consistent Java 17 builds.

## 🛠️ Technologies & Tools

![Java](https://img.shields.io/badge/Java-17%2B-007396?logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.6-6DB33F?logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15.4-4169E1?logo=postgresql)
![Testcontainers](https://img.shields.io/badge/Testcontainers-1.19.0-6DB33F?logo=docker)
![Maven](https://img.shields.io/badge/Maven-3.8.4-C71A36?logo=apache-maven)
![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5)
![Mockito](https://img.shields.io/badge/Mockito-5.x-FF6D00?logo=java)
![JaCoCo](https://img.shields.io/badge/JaCoCo-Coverage-29C1E3?logo=java)
![Jakarta Validation](https://img.shields.io/badge/Jakarta%20Validation-3.0-FF6D00?logo=java)

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/pruebas/app/
│   │   ├── controller/
│   │   │   └── UserController.java          # REST controller for User operations
│   │   ├── model/
│   │   │   └── User.java                    # JPA entity
│   │   ├── repository/
│   │   │   └── UserRepository.java          # Spring Data JPA repository
│   │   └── SpringbootTestcontainersApplication.java  # Main application class
│   └── resources/
│       └── application.yml                  # Configuration
│
└── test/
    └── java/com/pruebas/app/
        ├── model/
        │   └── UserTest.java                # Unit tests (@Tag("unit"))
        ├── controller/
        │   └── UserControllerComponentTest.java  # Component tests with @WebMvcTest + Mockito (@Tag("component"))
        └── integration/
            └── UserRepositoryIntegrationTest.java # Integration tests with Testcontainers (@Tag("integration"))
```

## 🚀 Setup & Installation

### Prerequisites
- Java 17 (OpenJDK recommended)
- Maven 3.8.4 or higher
- Docker (for Testcontainers)

### Maven Toolchains Setup (Recommended)
1. Create `~/.m2/toolchains.xml` with:
   ```xml
   <toolchains>
     <toolchain>
       <type>jdk</type>
       <provides>
         <version>17</version>
         <vendor>openjdk</vendor>
       </provides>
       <configuration>
         <jdkHome>/path/to/your/jdk17</jdkHome>
       </configuration>
     </toolchain>
   </toolchains>
   ```
2. Replace `/path/to/your/jdk17` with your actual JDK 17 path

### Quick Start

1. **Run the application**
   ```bash
   mvn spring-boot:run
   ```
2. **Generate test coverage report**
   ```bash
   mvn clean verify
   # View report at: target/site/jacoco/index.html
   ```

## 🧪 Testing Strategy

### 1. Unit Tests
- Located in: `src/test/java/com/pruebas/app/model/`
- Tests individual model classes in isolation
- No Spring context needed
- Extremely fast execution
- Tagged with `@Tag("unit")`

### 2. Component Tests (`@WebMvcTest` + Mockito)
- Located in: `src/test/java/com/pruebas/app/controller/`
- Tests REST controllers in isolation
- Uses **Mockito** to mock the repository layer
- Fast execution with in-memory components
- Tagged with `@Tag("component")`
- **Mockito Benefits**:
  - Isolates controller logic from database dependencies
  - Allows testing error scenarios easily
  - Provides fine-grained control over mock behavior
  - Verifies interactions between controller and repository

### 3. Integration Tests (Testcontainers)
- Located in: `src/test/java/com/pruebas/app/integration/`
- Uses real PostgreSQL database in Docker
- Tests the full application context
- Includes database operations and validations
- Slower but more reliable
- Tagged with `@Tag("integration")`

### Test Coverage with JaCoCo
- Code coverage reports generated in `target/site/jacoco/`
- Run `mvn clean verify` to generate reports
- Enforces minimum coverage thresholds
- HTML reports available at `target/site/jacoco/index.html`

### Mockito Usage Examples
```java
// Mock the repository
@MockBean
private UserRepository userRepository;

// Setup mock behavior
when(userRepository.findById(1L)).thenReturn(Optional.of(user));

// Verify interactions
verify(userRepository, times(1)).findById(1L);
verifyNoMoreInteractions(userRepository);

// Mock exceptions
when(userRepository.save(any())).thenThrow(new RuntimeException("DB Error"));
```

## 🛠 Maven Commands

### Running Tests
```bash
# Run all tests (unit + integration)
./mvn test

# Run only unit tests
./mvn test -Dgroups=unit

# Run only component tests (with Mockito)
./mvn test -Dgroups=component

# Run integration tests (requires Docker)
./mvn verify -Dgroups=integration

# Run a specific test class
./mvn test -Dtest=UserControllerComponentTest

# Run a specific test method
./mvn test -Dtest=UserControllerComponentTest#whenGetAllUsers_thenReturnListOfUsers

# Run with test coverage (requires JaCoCo)
./mvn clean test jacoco:report

# Run in debug mode
./mvn -Dmaven.surefire.debug test
```

### Build & Run
```bash
# Build the application
./mvn clean package

# Run the application
java -jar target/springboot-testcontainers-0.0.1-SNAPSHOT.jar
```

## 🎯 Key Features

- **Modern Java 17** with latest language features
- **Spring Boot 3.2** with Spring Data JPA
- **Mockito** for mocking dependencies in component tests
- **Testcontainers** for reliable integration testing
- **JaCoCo** for code coverage reporting
- **Maven Toolchains** for consistent Java 17 builds
- **Jakarta Validation** for request validation
- **RESTful API** with proper HTTP status codes
- **Comprehensive test coverage** with unit, component, and integration tests
- **Test categorization** using JUnit 5 `@Tag` annotations

## 🌐 API Endpoints

- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users` - Create a new user
- `PUT /api/users/{id}` - Update a user
- `DELETE /api/users/{id}` - Delete a user

## 🧪 Testing the API

### Create a new user
```
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User"}'
```

### Get all users
```
curl http://localhost:8080/api/users
```

