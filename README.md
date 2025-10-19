# User Registration and Login Application

A simple Spring Boot application with Thymeleaf for user registration and login functionality.

## Features

- User registration with validation
- User login with Spring Security
- Dashboard showing all registered users
- Responsive Bootstrap UI
- H2 in-memory database for development

## Technologies Used

- Spring Boot 3.2.0
- Spring Security
- Spring Data JPA
- Thymeleaf
- H2 Database
- Bootstrap 5.3.0
- Maven

## How to Run

1. Make sure you have Java 17+ installed
2. Navigate to the project directory
3. Run the application using Maven:
   ```bash
   mvn spring-boot:run
   ```
4. Open your browser and go to `http://localhost:8081`

## Application Flow

1. **Home Page** (`/`) - Redirects to login page
2. **Login Page** (`/login`) - User login form
3. **Registration Page** (`/register`) - User registration form
4. **Dashboard** (`/dashboard`) - Shows all registered users (requires authentication)

## Database Access

- H2 Console: `http://localhost:8081/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (leave empty)

## Default User

After starting the application, you can register a new user through the registration page. The first registered user will be able to see all users in the dashboard.

## Security Features

- Password encryption using BCrypt
- Session-based authentication
- CSRF protection disabled for simplicity
- Form-based login/logout

## Project Structure

```
src/
├── main/
│   ├── java/com/example/userregistrationapp/
│   │   ├── config/          # Security configuration
│   │   ├── controller/      # REST controllers
│   │   ├── entity/          # JPA entities
│   │   ├── repository/      # Data repositories
│   │   ├── service/         # Business logic
│   │   └── UserRegistrationAppApplication.java
│   └── resources/
│       ├── static/css/      # CSS files
│       ├── templates/       # Thymeleaf templates
│       └── application.properties
└── test/                    # Test files
```