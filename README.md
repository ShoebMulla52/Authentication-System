# Authentication-System

# 🔐 Spring Boot JWT Authentication System

A complete authentication and authorization system built using **Java, Spring Boot, Spring Security, JWT, MySQL, and BCrypt Password Encryption**. This project demonstrates a production-style authentication flow with user registration, login, JWT-based security, protected APIs, and password recovery.

---

# 🚀 Features

* User Registration (Signup)
* User Login (Signin)
* JWT Token Generation
* JWT Token Validation
* Spring Security Authentication
* BCrypt Password Encryption
* Role-Based Authentication (`ROLE_USER`)
* Protected REST APIs
* Forgot Password
* Reset Password
* Reset Token Generation using UUID
* Email Integration using Spring Mail (SMTP)
* MySQL Database Integration
* DTO Validation using Jakarta Validation
* RESTful API Design

---

# 🛠️ Tech Stack

### Backend

* Java 17
* Spring Boot 4.x
* Spring Security
* Spring Data JPA
* Hibernate
* MySQL
* JWT (JJWT)
* BCrypt Password Encoder
* Spring Mail
* Maven
* Lombok

---

# 📁 Project Structure

```text
src
 ├── controller
 │      ├── AuthController
 │      └── DashboardController
 │
 ├── dto
 │      ├── LoginRequest
 │      ├── LoginResponse
 │      ├── SignupRequest
 │      ├── SignupResponse
 │      ├── ForgotPasswordRequest
 │      └── ResetPasswordRequest
 │
 ├── entity
 │      └── User
 │
 ├── repository
 │      └── UserRepository
 │
 ├── service
 │      ├── UserService
 │      ├── UserServiceImpl
 │      ├── EmailService
 │      └── EmailServiceImpl
 │
 ├── security
 │      ├── JwtService
 │      ├── JwtAuthenticationFilter
 │      ├── CustomUserDetails
 │      ├── CustomUserDetailsService
 │      ├── SecurityConfig
 │      └── SecurityBeansConfig
 │
 └── AuthenticationSystemApplication
```

---

# ⚙️ Authentication Flow

```text
User Signup
      │
      ▼
Password Encrypted (BCrypt)
      │
      ▼
Stored in MySQL
      │
      ▼
User Login
      │
      ▼
AuthenticationManager
      │
      ▼
CustomUserDetailsService
      │
      ▼
JWT Token Generated
      │
      ▼
Client Stores JWT
      │
      ▼
Protected API Request
      │
      ▼
JWT Authentication Filter
      │
      ▼
Access Granted
```

---

# 🔑 Forgot Password Flow

```text
Forgot Password Request
          │
          ▼
Generate UUID Reset Token
          │
          ▼
Save Token in Database
          │
          ▼
Send Email
          │
          ▼
Reset Password API
          │
          ▼
Validate Token
          │
          ▼
Update Password (BCrypt)
          │
          ▼
Clear Reset Token
```

---

# 🗄️ Database

## Users Table

| Column      | Type             |
| ----------- | ---------------- |
| id          | BIGINT           |
| full_name   | VARCHAR          |
| email       | VARCHAR (Unique) |
| password    | VARCHAR          |
| role        | VARCHAR          |
| reset_token | VARCHAR          |
| created_at  | TIMESTAMP        |

---

# 🔗 REST APIs

## Authentication APIs

| Method | Endpoint                    | Description          |
| ------ | --------------------------- | -------------------- |
| POST   | `/api/auth/signup`          | Register User        |
| POST   | `/api/auth/login`           | Login User           |
| POST   | `/api/auth/forgot-password` | Generate Reset Token |
| POST   | `/api/auth/reset-password`  | Reset Password       |

---

## Protected APIs

| Method | Endpoint         | Description                      |
| ------ | ---------------- | -------------------------------- |
| GET    | `/api/dashboard` | Accessible only with a valid JWT |

---

# 🔐 Security

* BCrypt Password Encryption
* JWT Authentication
* Stateless Authentication
* Spring Security Filter Chain
* Protected REST Endpoints
* Role-Based Authorization
* Email Validation
* Request Validation

---

# 📬 Email Configuration

Configure SMTP properties in `application.properties`:

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=YOUR_EMAIL@gmail.com
spring.mail.password=YOUR_GOOGLE_APP_PASSWORD

spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

---

# ▶️ Running the Project

1. Clone the repository.
2. Create a MySQL database.
3. Update database credentials in `application.properties`.
4. Configure Gmail SMTP credentials.
5. Run the Spring Boot application.
6. Test APIs using Postman.

---

# 📌 Future Enhancements

* Refresh Token
* Access Token Expiration Handling
* Email Verification
* Account Activation
* Docker Support
* Swagger/OpenAPI Documentation
* Global Exception Handling
* Audit Logging
* Rate Limiting
* Two-Factor Authentication (2FA)
* React Frontend
* Deployment to Cloud (AWS/Azure/Render)

---

# 👨‍💻 Author

**Shoeb Mulla**

Java Full Stack Developer

---

# ⭐ Project Highlights

* Production-style Authentication System
* JWT-Based Security
* Spring Security Best Practices
* Password Recovery via Email
* Clean Layered Architecture
* Interview-Ready Project
* GitHub Portfolio Project
