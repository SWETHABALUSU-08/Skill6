# Spring MVC Library System

## Project Structure
```
SpringMVCLibrary/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── library/
│       │           ├── controller/
│       │           │   └── LibraryController.java
│       │           ├── model/
│       │           │   └── Book.java
│       │           └── LibraryApplication.java
│       └── resources/
│           └── application.properties
└── pom.xml
```

## How to Run
1. Navigate to project directory: `cd SpringMVCLibrary`
2. Run: `mvn spring-boot:run`
3. Application starts on: http://localhost:8080

## API Endpoints

### 1. Welcome Message
- **URL**: `GET /welcome`
- **Response**: String message
- **Test**: http://localhost:8080/welcome

### 2. Total Books Count
- **URL**: `GET /count`
- **Response**: Integer (150)
- **Test**: http://localhost:8080/count

### 3. Sample Book Price
- **URL**: `GET /price`
- **Response**: Double (299.99)
- **Test**: http://localhost:8080/price

### 4. List of Books
- **URL**: `GET /books`
- **Response**: List of book titles
- **Test**: http://localhost:8080/books

### 5. Book Details by ID
- **URL**: `GET /books/{id}`
- **Response**: Book details with path variable
- **Test**: http://localhost:8080/books/1

### 6. Search Books
- **URL**: `GET /search?title={title}`
- **Response**: Search confirmation message
- **Test**: http://localhost:8080/search?title=Java

### 7. Author Information
- **URL**: `GET /author/{name}`
- **Response**: Formatted message with author name
- **Test**: http://localhost:8080/author/Shakespeare

### 8. Add Book (POST)
- **URL**: `POST /addbook`
- **Body**: JSON Book object
- **Response**: Success message
- **Test with curl**:
```bash
curl -X POST http://localhost:8080/addbook -H "Content-Type: application/json" -d "{\"id\":1,\"title\":\"Java Programming\",\"author\":\"John Doe\",\"price\":49.99}"
```

### 9. View All Added Books
- **URL**: `GET /viewbooks`
- **Response**: List of all Book objects
- **Test**: http://localhost:8080/viewbooks

## Testing with Postman

### GET Requests
Simply paste the URLs in browser or Postman

### POST Request (Add Book)
1. Open Postman
2. Select POST method
3. URL: http://localhost:8080/addbook
4. Headers: Content-Type = application/json
5. Body (raw JSON):
```json
{
  "id": 1,
  "title": "Spring Boot Guide",
  "author": "Jane Smith",
  "price": 39.99
}
```
6. Send request
7. View added books: GET http://localhost:8080/viewbooks

## Technologies
- Spring Boot 2.7.14
- Spring Web MVC
- Java 8+
- Maven
