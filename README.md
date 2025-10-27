# Spring Boot Exception Handling Practice

This Spring Boot application demonstrates exception handling using `@ControllerAdvice` with a method that intentionally throws an exception.

## Project Structure

```
src/main/java/com/example/exceptionhandling/
├── SpringBootExceptionHandlingPracticeApplication.java  # Main application class
├── controller/
│   └── UserController.java                             # REST controller with various endpoints
├── advice/
│   └── GlobalExceptionHandler.java                     # Controller Advice with exception throwing method
└── exception/
    ├── CustomException.java                            # Custom exception class
    └── ResourceNotFoundException.java                  # Resource not found exception
```

## Key Features

### Controller Advice with Exception Throwing Method

The `GlobalExceptionHandler` class contains a method that intentionally throws an exception:

```java
@ExceptionHandler(RuntimeException.class)
public ResponseEntity<Map<String, Object>> handleRuntimeException(RuntimeException ex) {
    // This method intentionally throws an exception to demonstrate Controller Advice exception throwing
    throw new IllegalStateException("Controller Advice method intentionally throwing exception: " + ex.getMessage());
}
```

### Exception Handling

The application handles various types of exceptions:

- `ResourceNotFoundException` - Returns 404 Not Found
- `CustomException` - Returns 500 Internal Server Error
- `IllegalArgumentException` - Returns 400 Bad Request
- `MethodArgumentNotValidException` - Returns 400 Bad Request for validation errors
- `RuntimeException` - **Throws a new exception** (as requested)
- Generic `Exception` - Returns 500 Internal Server Error

## Running the Application

1. **Using Maven:**

   ```bash
   mvn spring-boot:run
   ```

2. **Using Java:**
   ```bash
   mvn clean package
   java -jar target/spring-boot-exception-handling-practice-1.0.0.jar
   ```

The application will start on `http://localhost:8080`

## Testing the Exception Handling

### 1. Test Normal User Retrieval

```bash
curl http://localhost:8080/api/users/1
```

### 2. Test Resource Not Found Exception

```bash
curl http://localhost:8080/api/users/999
```

### 3. Test Custom Exception

```bash
curl http://localhost:8080/api/users/500
```

### 4. Test Controller Advice Exception Throwing Method

```bash
curl http://localhost:8080/api/users/error
```

### 5. Test Validation Exception

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{}'
```

### 6. Test Invalid User ID

```bash
curl http://localhost:8080/api/users/-1
```

## Expected Behavior

- **Normal requests** (like `/api/users/1`) will return successful responses
- **Exception requests** will be caught by the appropriate exception handler
- **RuntimeException** will trigger the Controller Advice method that throws a new `IllegalStateException`
- All exception responses follow a consistent JSON format with timestamp, status, error, message, and path

## Exception Response Format

```json
{
  "timestamp": "2024-01-01T12:00:00",
  "status": 404,
  "error": "Resource Not Found",
  "message": "User with ID 999 not found",
  "path": "N/A"
}
```
