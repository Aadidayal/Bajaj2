# Bajaj Data Processor API

A Spring Boot REST API that processes and classifies input data arrays, categorizing them into odd numbers, even numbers, alphabets, and special characters.

## Project Overview

This project implements a POST endpoint at `/bfhl` that accepts an array of string elements and returns:
- Classification of elements (odd/even numbers, alphabets, special characters)
- Sum of all numbers
- Reversed and alternating case concatenation of all alphabets
- User metadata (user_id, email, roll_number)

## Features

- **Data Classification**: Automatically categorizes input into different data types
- **Mathematical Operations**: Calculates sum of numeric values
- **String Processing**: Handles complex string concatenation with alternating case
- **Comprehensive Testing**: Includes multiple test cases covering various scenarios
- **Clean Architecture**: Separation of concerns with Controller-Service pattern

## Tech Stack

- **Framework**: Spring Boot 2.7.14
- **Language**: Java 11
- **Build Tool**: Maven
- **Testing**: JUnit 4
- **Runtime**: Embedded Tomcat

## Project Structure

```
src/
├── main/
│   ├── java/com/processor/
│   │   ├── BajajProcessorMain.java          (Application Entry Point)
│   │   ├── controller/
│   │   │   └── BajajDataController.java     (REST Endpoint)
│   │   ├── service/
│   │   │   ├── DataCategoryService.java     (Service Interface)
│   │   │   └── DataCategoryServiceImpl.java  (Service Implementation)
│   │   └── dto/
│   │       ├── DataProcessingRequest.java   (Request DTO)
│   │       └── ProcessingResultResponse.java(Response DTO)
│   └── resources/
│       └── application.properties            (Configuration)
└── test/
    └── java/com/processor/service/
        └── DataCategoryServiceImplTest.java  (Unit Tests)
```

## Building the Project

### Prerequisites
- Java 11 or higher
- Maven 3.6+

### Build Steps

```bash
# Navigate to project directory
cd path/to/project

# Clean and build
mvn clean package

# The JAR file will be created at: target/bajaj-processor-1.0.0.jar
```

## Running Locally

### Option 1: Using Maven
```bash
mvn spring-boot:run
```

### Option 2: Using JAR file
```bash
java -jar target/bajaj-processor-1.0.0.jar
```

The application will start on `http://localhost:8080`

## API Documentation

### Endpoint: POST /bfhl

**Request Format:**
```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

**Response Format:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

**Response Details:**
- `is_success`: Boolean indicating operation success
- `user_id`: User identifier in format lowercase_firstname_lastname_ddmmyyyy
- `email`: User email address
- `roll_number`: College roll number
- `odd_numbers`: Array of odd numbers from input (as strings)
- `even_numbers`: Array of even numbers from input (as strings)
- `alphabets`: Array of alphabetic elements converted to uppercase
- `special_characters`: Array of special characters found
- `sum`: String representation of sum of all numbers
- `concat_string`: Reversed alphabets with alternating case pattern

## Running Tests

### Run all tests
```bash
mvn test
```

### Run specific test class
```bash
mvn test -Dtest=DataCategoryServiceImplTest
```

### Test Cases Included
1. **Example A**: Mixed input with numbers and special characters
2. **Example B**: Complex input with multiple element types
3. **Example C**: Pure alphabetic input
4. **Empty Input**: Handling empty arrays
5. **Only Numbers**: Testing numeric classification
6. **Only Alphabets**: Testing alphabet processing
7. **Only Special Characters**: Testing special character handling
8. **Mixed Content**: Testing mixed element strings
9. **Large Numbers**: Testing numeric sum calculations
10. **Response Structure**: Validating complete response structure

## Deployment on Render

### Prerequisites
- Render account (https://render.com)
- GitHub repository with this code

### Deployment Steps

1. **Push to GitHub**
   ```bash
   git init
   git add .
   git commit -m "Initial commit"
   git remote add origin <your-repo-url>
   git push -u origin main
   ```

2. **Create Service on Render**
   - Login to Render
   - Click "New +" button
   - Select "Web Service"
   - Connect your GitHub repository
   - Configure:
     - **Name**: bajaj-processor
     - **Runtime**: Java 11
     - **Build Command**: `mvn clean package`
     - **Start Command**: `java -Dserver.port=$PORT -jar target/bajaj-processor-1.0.0.jar`
   - Click "Create Web Service"

3. **Monitor Deployment**
   - Render will automatically build and deploy your application
   - Once deployed, you'll receive a public URL
   - Your API will be available at: `https://<your-service-name>.onrender.com/bfhl`

## Example Usage

### Using cURL
```bash
curl -X POST https://<your-service-name>.onrender.com/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a", "1", "334", "4", "R", "$"]}'
```

### Using Postman
1. Create new POST request
2. URL: `https://<your-service-name>.onrender.com/bfhl`
3. Body (raw JSON):
   ```json
   {"data": ["a", "1", "334", "4", "R", "$"]}
   ```
4. Send request

## Algorithm Explanation

### Data Classification
- **Numbers**: Strings that can be parsed as Long values
- **Alphabets**: Strings containing only alphabetic characters
- **Special Characters**: Individual characters that are neither alphanumeric nor whitespace
- **Mixed Content**: Elements are processed character by character

### Sum Calculation
- All numeric elements are summed
- Numeric values from mixed content are also included

### Concatenation String Logic
1. Extract all alphabetic characters and convert to uppercase
2. Reverse the entire string
3. Apply alternating case pattern (first char uppercase, second lowercase, etc.)

### Example
Input: `["a", "1", "334", "4", "R", "$"]`
- Alphabets extracted: A, R
- Reversed: R, A
- Alternating case: R (upper), a (lower) = "Ra"

## Performance Considerations

- Single-pass processing of input data
- Linear time complexity O(n)
- Memory efficient string building
- Suitable for production use

## Error Handling

- Invalid JSON requests return HTTP 400
- Server errors return HTTP 500
- All endpoints validate input before processing

## Code Quality

- Follows Spring Boot conventions
- Clean code principles applied
- Comprehensive test coverage
- Clear variable naming and documentation
- Separation of concerns with layered architecture

## License

This project is provided as-is for educational purposes.

## Support

For issues or questions, review the code comments and test cases for detailed logic explanation.
