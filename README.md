# 🎓 Student Course Registration System

A backend REST API built using **Spring Boot** that allows students to register for courses, ensuring proper validation, data integrity, and clean architecture.

This project demonstrates **real-world backend development practices** including layered architecture, DTO-based validation, custom exception handling, transactional workflows, and database integrity enforcement.

---

## 🚀 Features

* **Create and manage** Students and Courses.
* **Register** a student to a course with duplicate prevention.
* **Fetch registrations** by student (roll number) or course (course code).
* **Centralized exception handling** with meaningful HTTP responses.
* **Field-level validation** with clear error messages.

---

## 🧱 Tech Stack

* **Java** & **Spring Boot**
* **Spring Data JPA** & **Hibernate**
* **MySQL**
* **Bean Validation** (Jakarta Validation)
* **Maven**

---

## 🏗️ Architecture Overview

The project follows a **layered architecture**:  
`Controller` → `Service` → `Repository` → `Database`



### Key Design Decisions
* **DTOs** are used to separate API contracts from entities.
* **Service layer** contains all business logic.
* **Repositories** handle persistence.
* **Custom exceptions** represent business rule violations.
* **GlobalExceptionHandler** centralizes error handling.
* **Explicit join entity** (`CourseRegistration`) avoids direct Many-to-Many mapping problems.

---

## 🧩 Domain Model

### Entities
* `Student`
* `Course`
* `CourseRegistration`

### Relationships
* A student can register for multiple courses.
* A course can have multiple students.
* Registration is handled via a **join entity** to allow future extensibility.

---

## 📌 API Endpoints

### 👤 Student APIs
| Method | Endpoint | Description |
|:---|:---|:---|
| POST | `/students` | Create a student |
| GET | `/students` | Get all students |

### 📘 Course APIs
| Method | Endpoint | Description |
|:---|:---|:---|
| POST | `/courses` | Create a course |
| GET | `/courses` | Get all courses |

### 📝 Course Registration APIs
| Method | Endpoint | Description |
|:---|:---|:---|
| POST | `/registrations` | Register student to course |
| GET | `/registrations/student/{rollNumber}` | Get registrations by student |
| GET | `/registrations/course/{courseCode}` | Get registrations by course |

---

## ✅ Validation Rules

Validation is applied at the **DTO layer** using Bean Validation:
* **Roll number**: Exactly 11 characters.
* **Course code**: Exactly 9 characters.
* **Names**: Non-blank and within valid length ranges.

---

## ❗ Error Handling

All exceptions are handled centrally using `@RestControllerAdvice`.

### HTTP Status Mapping
* **404 NOT FOUND** → Student / Course not found
* **409 CONFLICT** → Duplicate roll number, duplicate course code, or already registered
* **400 BAD REQUEST** → Validation errors

---

## 🧠 Key Learning Outcomes

* Clean separation of concerns using **layered architecture**.
* Proper use of **DTOs** for API design.
* **Business-rule validation** in the service layer.
* **Database integrity** using unique constraints.
* **Transaction management** to avoid race conditions.

---

## ▶️ How to Run Locally

1. **Clone the repository**
   ```bash
   git clone [https://github.com/arunpalanivel/student-course-registration.git](https://github.com/arunpalanivel/student-course-registration.git)
   ```

### 2. Configure MySQL
Update your `application.properties` with your database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_db_name
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Run the application

```bash
mvn spring-boot:run
```

### 4. Access the API
The server runs at: `http://localhost:8080`

---

## 🔮 Future Enhancements
- [ ] Pagination for large datasets
- [ ] Authentication & role-based access
- [ ] Course capacity limits
- [ ] API documentation using Swagger/OpenAPI
- [ ] Unit & integration tests

## 👨‍💻 Author

**Arun Palanivel** *Backend Developer (Java | Spring Boot)* 
* **GitHub:** [arunpalanivel](https://github.com/arunpalanivel)
* **LinkedIn:** [arunpalanivel23](https://linkedin.com/in/arunpalanivel23)

---

## ⭐ Final Note

This project demonstrates real backend engineering principles, not just CRUD operations. It is designed to be interview-ready and easily extensible for larger academic systems.
