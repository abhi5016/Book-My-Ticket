# 🎬 Book My Ticket

A full-stack **Movie Ticket Booking System** built using **Spring Boot and Thymeleaf**. The application allows users to register, verify their accounts using OTP, browse movies and shows, select seats, book tickets, and manage their bookings. It also provides an admin dashboard for managing users, theaters, screens, seats, movies, and shows.

## 🚀 Features

### 👤 User Features

* User registration and login
* OTP-based account verification
* Resend OTP functionality
* Forgot password and password reset
* User profile management
* Browse available movies
* View theaters and shows
* Select movie shows
* Interactive seat selection
* Movie ticket booking
* View booking history
* View individual ticket details
* QR code generation for tickets
* Email notifications

### 🛠️ Admin Features

* Admin dashboard
* Manage users
* Block and unblock users
* Add, edit, and delete theaters
* Manage screens
* Manage seats and seat layouts
* Add, edit, and delete movies
* Manage movie shows
* Manage bookings and tickets

### 💳 Payment & Media

* Razorpay payment integration
* Cloudinary integration for image upload and storage
* QR code generation using ZXing
* Email integration using Spring Mail

### ⚡ Additional Features

* Redis integration
* Form validation
* Global exception handling
* JPA/Hibernate database management
* Password encryption
* Data seeding
* Responsive Thymeleaf-based UI

---

## 🛠️ Technologies Used

| Technology      | Purpose                         |
| --------------- | ------------------------------- |
| Java 17         | Backend programming             |
| Spring Boot     | Application framework           |
| Spring MVC      | Web application and controllers |
| Spring Data JPA | Database interaction            |
| Hibernate       | ORM                             |
| Thymeleaf       | Server-side UI                  |
| MySQL           | Relational database             |
| Redis           | Caching/data storage            |
| Spring Mail     | Email services                  |
| Cloudinary      | Image storage                   |
| Razorpay        | Online payments                 |
| ZXing           | QR code generation              |
| Maven           | Dependency management           |
| Lombok          | Boilerplate code reduction      |
| HTML/CSS        | Frontend                        |

---

## 🏗️ Project Architecture

The project follows a layered architecture:

```text
Book-My-Ticket
│
├── Controller
│   └── Handles HTTP requests and responses
│
├── Service
│   └── Contains business logic
│
├── Repository
│   └── Handles database operations
│
├── Entity
│   └── Database entity classes
│
├── DTO
│   └── Data Transfer Objects
│
├── Config
│   └── Application configurations
│
├── Util
│   └── Helper and utility classes
│
├── Exception
│   └── Global exception handling
│
└── Templates
    └── Thymeleaf HTML pages
```

---

## 📂 Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── com/jsp/book/
│   │       ├── config/
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── entity/
│   │       ├── exception/
│   │       ├── repository/
│   │       ├── service/
│   │       └── util/
│   │
│   └── resources/
│       ├── static/
│       ├── templates/
│       └── application.yaml
│
└── test/
    └── java/
```

---

## 🗄️ Database

The application uses **MySQL**.

The database is configured with:

```text
Database: book-my-ticket
Host: localhost
Port: 3306
```

Spring Data JPA and Hibernate are used to manage database entities and relationships.

Main entities include:

* User
* Movie
* Theater
* Screen
* Seat
* Show
* ShowSeat
* BookedTicket

---

## ⚙️ Prerequisites

Before running the application, install:

* Java 17 or later
* Maven
* MySQL
* Redis
* Git
* Eclipse or IntelliJ IDEA

You will also need accounts/configuration for services such as:

* Cloudinary
* Razorpay
* Gmail/SMTP for email functionality

---

## 🔧 Configuration

Update your `application.yaml` with your local configuration.

Example:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/book-my-ticket?createDatabaseIfNotExist=true
    username: root
    password: YOUR_DATABASE_PASSWORD

  data:
    redis:
      host: localhost
      port: 6379

  mail:
    host: smtp.gmail.com
    port: 587
    username: YOUR_EMAIL
    password: YOUR_EMAIL_APP_PASSWORD

cloudinary:
  url: YOUR_CLOUDINARY_URL
```

Configure your Razorpay credentials in the appropriate application configuration before using online payments.

> ⚠️ **Security:** Never commit real passwords, API keys, Cloudinary credentials, Razorpay keys, or email credentials to a public GitHub repository.

---

## ▶️ How to Run

### 1. Clone the repository

```bash
git clone https://github.com/abhi5016/Book-My-Ticket.git
```

### 2. Open the project

Import the project into Eclipse as a **Maven Project**.

### 3. Start MySQL

Make sure MySQL is running and the configured database is accessible.

### 4. Start Redis

Make sure Redis is running on:

```text
localhost:6379
```

### 5. Configure application.yaml

Update your database, email, Cloudinary, and payment configuration.

### 6. Run the Spring Boot application

Run:

```text
BookMyTicketApplication.java
```

Or using Maven:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

### 7. Open the application

The application runs on:

```text
http://localhost:8089
```

---

## 🔐 Authentication Flow

```text
User Registration
       ↓
OTP Verification
       ↓
Account Activated
       ↓
Login
       ↓
Browse Movies
       ↓
Select Show
       ↓
Select Seats
       ↓
Confirm Booking
       ↓
Payment
       ↓
Ticket Generated
       ↓
QR Code / Booking Details
```

---

## 🎟️ Booking Flow

```text
Movie
  ↓
Theater
  ↓
Show
  ↓
Seat Selection
  ↓
Booking Confirmation
  ↓
Payment
  ↓
Ticket
  ↓
QR Code
```

---

## 📸 Main Modules

### User Management

Users can register, verify their accounts, login, update their profile, and reset their passwords.

### Movie Management

Admins can:

* Add movies
* Edit movies
* Delete movies
* Manage available movies

### Theater Management

Admins can:

* Add theaters
* Edit theaters
* Delete theaters
* Manage screens

### Seat Management

The system supports:

* Seat creation
* Seat layouts
* Seat availability
* Show-specific seat management

### Show Management

Admins can create and manage movie shows associated with theaters and screens.

### Ticket Management

Users can:

* Select seats
* Confirm bookings
* Make payments
* View booking history
* View ticket details
* Generate QR codes

---

## 🔮 Future Enhancements

* Deploy the application to a cloud platform
* Add movie search and filtering
* Add movie ratings and reviews
* Add multiple payment methods
* Add automated ticket cancellation/refund
* Add REST API documentation using Swagger/OpenAPI
* Add automated unit and integration tests
* Add Docker support
* Improve admin analytics and reporting

---

## 👨‍💻 Author

**Abhishek**

GitHub:
https://github.com/abhi5016

---

## 📄 License

This project is intended for educational and portfolio purposes.
