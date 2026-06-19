# EventEase - Event Management Backend System

EventEase is a backend REST API built with **Spring Boot**, **Spring Data JPA**, and **PostgreSQL** to manage users, events, and event registrations.

---

## 🚀 Features

- **User Management**: Create users and view all registered users.
- **Event Management (CRUD)**: Create events, retrieve event details, list all events, update events, and delete events.
- **Registration System**: Register users for specific events and query registrations.
- **DTO Layer & Validation**: Strict request payload validation using JSR-380 validation annotations (`@NotBlank`, `@Size`, `@NotNull`, `@Email`).
- **Centralized Exception Handling**: central handling of resource lookup failures, invalid payloads, and database constraints.
- **Command Line Support**: Configured to run directly using `mvn exec:java`.

---

## 🛠️ Tech Stack

- **Language**: Java 17
- **Framework**: Spring Boot 3.5.4
- **Database**: PostgreSQL
- **ORM**: Spring Data JPA / Hibernate
- **Build Tool**: Maven
- **Utilities**: Lombok, Jakarta Validation

---

## 🗄️ Database Setup

1. Open your PostgreSQL client (like pgAdmin or psql) and create a database named `eventease`:
   ```sql
   CREATE DATABASE eventease;
   ```

2. Open the application's configuration file:
   👉 [application.properties](src/main/resources/application.properties)

3. Update the database credentials to match your PostgreSQL server:
   ```properties
   spring.datasource.username=your_postgres_username
   spring.datasource.password=your_postgres_password
   ```

4. Tables will be created automatically on startup by Hibernate (`spring.jpa.hibernate.ddl-auto=update`), but you can also manually run this DDL:
   ```sql
   CREATE TABLE users (
       id BIGSERIAL PRIMARY KEY,
       name VARCHAR(255) NOT NULL,
       email VARCHAR(255) UNIQUE NOT NULL
   );

   CREATE TABLE events (
       id BIGSERIAL PRIMARY KEY,
       title VARCHAR(100) NOT NULL,
       description TEXT NOT NULL,
       date DATE NOT NULL,
       location VARCHAR(255) NOT NULL
   );

   CREATE TABLE registrations (
       id BIGSERIAL PRIMARY KEY,
       registration_date DATE NOT NULL,
       user_id BIGINT NOT NULL,
       event_id BIGINT NOT NULL,
       CONSTRAINT fk_registration_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
       CONSTRAINT fk_registration_event FOREIGN KEY (event_id) REFERENCES events(id) ON DELETE CASCADE
   );
   ```

---

## 🏃 Running the Application

In the project root directory, compile and run the application:

```bash
mvn clean compile
mvn exec:java
```
*(Alternatively, you can also use `mvn spring-boot:run`)*

The server will start on port **8080**.

---

## 📡 API Endpoints

### User Endpoints
| HTTP Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| **POST** | `/api/users` or `/users` | Create a new user | [UserDTO](src/main/java/com/eventease/dto/UserDTO.java) |
| **GET** | `/api/users` or `/users` | List all users | *None* |

### Event Endpoints
| HTTP Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| **POST** | `/api/events` | Create a new event (returns DTO) | [EventRequestDTO](src/main/java/com/eventease/dto/EventRequestDTO.java) |
| **POST** | `/events` | Create a new event (returns Entity) | [EventDTO](src/main/java/com/eventease/dto/EventDTO.java) |
| **GET** | `/api/events` | Retrieve all events | *None* |
| **GET** | `/api/events/{id}` | Retrieve event by ID | *None* |
| **PUT** | `/api/events/{id}` | Update event details | [EventRequestDTO](src/main/java/com/eventease/dto/EventRequestDTO.java) |
| **DELETE** | `/api/events/{id}` | Delete an event | *None* |

### Registration Endpoints
| HTTP Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| **POST** | `/api/registrations` or `/registrations` | Register a user to an event | [RegistrationDTO](src/main/java/com/eventease/dto/RegistrationDTO.java) |
| **GET** | `/api/registrations/event/{eventId}` | Get all registrations for an event | *None* |

---

## 🐞 Buggy Code Debugging (EventServiceImpl Fixes)

The original buggy service implementation had several issues that were identified and fixed:

```java
// BUGGY CODE:
public class EventServiceImpl implements EventService {
    @Autowired
    private EventRepository eventRepo;
    
    @Override
    public Event createEvent(Event event) {
        if(event.getTitle().length() < 0) {
            throw new RuntimeException("Invalid title");
        }
        return eventRepo.save(event);
    }
}
```

### 🔍 Issues Identified & Fixes Applied:
1. **Impossible Length Check**:
   - *Issue*: `event.getTitle().length() < 0` is logically impossible (String length is always $\ge 0$). If title was null, it threw a `NullPointerException`.
   - *Fix*: Replaced with a proper check `dto.getTitle() == null || dto.getTitle().trim().isEmpty()`.
2. **Field Injection**:
   - *Issue*: Used `@Autowired` on private field (`eventRepo`), which is hard to unit-test and goes against modern dependency injection guidelines.
   - *Fix*: Switched to constructor injection using Lombok's `@RequiredArgsConstructor` on the class level and declaring dependency as `private final`.
3. **Entity Exposing**:
   - *Issue*: Directly passed the JPA `Event` entity class into the service method signature, coupling the database layer to the API payload layer.
   - *Fix*: Handled conversion using `EventRequestDTO` as parameters and `EventResponseDTO` as return types.
4. **Raw Exception Type**:
   - *Issue*: Threw raw `RuntimeException`, preventing specialized exception mapping in the global controller advice.
   - *Fix*: Threw standard `IllegalArgumentException`, which is caught and mapped to `400 Bad Request` in the centralized global exception handler.

---

## 🧪 API Execution Screenshots (Postman)

Below are the Postman execution screenshots showing the successful requests and responses for the core endpoints:

### 1. Create User
![Create User](screenshots/create_user.png)

### 2. Create Event
![Create Event](screenshots/create_event.png)

### 3. Register User to Event
![Register User to Event](screenshots/register_user.png)

### 4. Get All Registrations for Event
![Get All Registrations for Event](screenshots/get_registrations.png)
