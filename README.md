# Spring Boot Ticket Booking Application

A REST API-based ticket booking system built with Spring Boot, Spring Security, and PostgreSQL.

## Features

- **Ticket Booking**: Book tickets with booking request validation
- **Database Management**: Flyway migrations for database versioning
- **Security**: Spring Security configuration with Keycloak integration
- **REST API**: RESTful endpoints for booking operations
- **Persistence**: JPA/Hibernate with PostgreSQL database

## Tech Stack

- **Framework**: Spring Boot
- **Language**: Java
- **Database**: PostgreSQL (Aiven Cloud)
- **Persistence**: JPA/Hibernate
- **Security**: Spring Security with Keycloak
- **Migration**: Flyway
- **Build Tool**: Maven

## Project Structure

```
src/
├── main/
│   ├── java/com/ticket_booking/ver1/
│   │   ├── TicketBookingApplication.java      # Main Spring Boot application
│   │   ├── config/
│   │   │   ├── DataInitializer.java          # Database initialization
│   │   │   └── SecurityConfig.java           # Security configuration
│   │   ├── controller/
│   │   │   └── BookingController.java        # REST endpoints
│   │   ├── service/
│   │   │   └── BookingService.java           # Business logic
│   │   ├── repository/
│   │   │   └── BookingRepository.java        # Data access layer
│   │   ├── model/
│   │   │   └── Booking.java                  # Entity model
│   │   └── dto/
│   │       └── BookingRequest.java           # Data transfer object
│   └── resources/
│       ├── application.yml                   # Application configuration
│       ├── db/migration/
│       │   └── V1__init__schema.sql         # Database schema
│       └── static/
│           └── index.html                    # Frontend
└── test/
    └── java/com/ticket_booking/ver1/
        └── Ver1ApplicationTests.java         # Unit tests
```

## Prerequisites

- Java 11 or higher
- Maven 3.6+
- PostgreSQL 12+ (or use Aiven Cloud as configured)

## Configuration

### Database Configuration

The application uses PostgreSQL with the following configuration in `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://[host]:[port]/[database]?sslmode=require
    username: ${DB_USER:avnadmin}
    password: ${DB_PASS}
```

**Set environment variables before running:**

```bash
export DB_USER=your_db_user
export DB_PASS=your_db_password
```

### Server Configuration

- **Port**: 8081
- **Context Path**: /

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/masterfighter999/springboot-ticket-booking.git
cd springboot-ticket-booking
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Set Environment Variables

```bash
# Linux/Mac
export DB_USER=your_username
export DB_PASS=your_password

# Windows PowerShell
$env:DB_USER="your_username"
$env:DB_PASS="your_password"
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8081`

## API Endpoints

### Booking Endpoints

- **POST** `/api/bookings` - Create a new booking
  - Request body: `BookingRequest` (event, user, quantity)
  - Response: Created `Booking` entity

- **GET** `/api/bookings` - Retrieve all bookings

- **GET** `/api/bookings/{id}` - Get a specific booking

- **PUT** `/api/bookings/{id}` - Update a booking

- **DELETE** `/api/bookings/{id}` - Cancel a booking

## Database Migrations

Flyway automatically runs migrations from `src/main/resources/db/migration/`:

- **V1__init__schema.sql** - Initial database schema

Migrations are validated on startup (`validate-on-migrate: true`).

## Security

The application includes Spring Security configuration with support for:

- Keycloak authentication
- Request filtering and authorization
- CSRF protection (configurable)

See `SecurityConfig.java` for details.

## Testing

Run the test suite:

```bash
mvn test
```

Tests are located in `src/test/java/com/ticket_booking/ver1/`

## Building for Production

### Create an executable JAR

```bash
mvn clean package
```

The JAR will be created in `target/springboot-ticket-booking-{version}.jar`

### Run the JAR

```bash
java -jar target/springboot-ticket-booking-{version}.jar
```

## Troubleshooting

### Database Connection Issues

1. Verify environment variables are set correctly
2. Check database credentials
3. Ensure SSL mode is properly configured for PostgreSQL
4. Verify network connectivity to the database host

### Build Errors

1. Ensure Java version compatibility
2. Clear Maven cache: `mvn clean`
3. Rebuild: `mvn install`

### Migration Issues

- Check `V1__init__schema.sql` for syntax errors
- Verify database user has sufficient permissions
- Check Flyway history table for failed migrations

## Development

### IDE Setup

For IntelliJ IDEA or Eclipse:

1. Open the project root
2. Maven will automatically download dependencies
3. Configure run configuration with main class: `TicketBookingApplication`

### Adding New Features

1. Create new Entity in `model/`
2. Create Repository interface in `repository/`
3. Create Service logic in `service/`
4. Add Controller endpoints in `controller/`
5. Create DTO if needed in `dto/`
6. Add tests in `src/test/`

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For issues and questions, please open an issue on GitHub.

## Author

Developed by masterfighter999
