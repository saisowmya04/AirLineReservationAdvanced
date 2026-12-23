# ✈️ Airline Reservation System

## 📌 Project Overview

The **Airline Reservation System** is a web-based application developed using Java, Spring Boot, JSP, Hibernate, JDBC, and MySQL. It provides a platform for users to register, log in, search for available flights, book flight tickets, and manage their reservations.

The application also includes an Admin Dashboard that allows administrators to manage flight details and monitor customer bookings.

This project aims to simplify the airline ticket reservation process by providing an organized and user-friendly booking management system.

## 🚀 Key Features

### 👤 User Module
- User Registration and Login.
- Session-based user authentication.
- User Dashboard.
- Search flights based on source, destination, and departure date.
- View available flight details.
- Book flight tickets.
- Enter passenger details.
- Generate unique booking reference numbers.
- View personal booking history.
- Cancel confirmed bookings.
- Automatic seat availability updates after booking and cancellation.

### 🔐 Admin Module
- Admin Login.
- Admin Dashboard.
- View all available flights.
- Add new flights.
- Update existing flight details.
- Delete flight details.
- View all customer bookings.
- Monitor reservation information.

### ✈️ Flight Management
- Manage flight numbers and airline names.
- Manage source and destination locations.
- Maintain departure and arrival times.
- Display ticket prices.
- Track total seats and available seats.
- Validate seat availability before confirming bookings.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend Programming |
| Spring Boot 3.3.5 | Backend Framework |
| Spring MVC | Web Application Architecture |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| JDBC | Database Connectivity |
| MySQL | Database |
| JSP | Frontend Development |
| HTML | Web Page Structure |
| CSS | Styling |
| JavaScript | Client-side Functionality |
| Apache Maven | Dependency Management |
| Apache Tomcat | Application Server |

## 🏗️ Project Architecture

The application follows a layered architecture:

1. **Controller Layer:** Handles HTTP requests and manages navigation between pages.
2. **Service Layer:** Contains business logic for users, flights, and bookings.
3. **Repository Layer:** Performs database operations using Spring Data JPA.
4. **DAO Layer:** Handles JDBC-based seat management operations.
5. **Entity Layer:** Represents database entities such as User, Flight, and Booking.
6. **View Layer:** JSP pages provide the user interface.

## 📂 Project Structure

```text
AirlineReservationAdvanced/
│
├── src/main/java/com/airline/
│   ├── config/
│   ├── controller/
│   │   ├── AdminController.java
│   │   ├── BookingController.java
│   │   ├── FlightController.java
│   │   ├── HomeController.java
│   │   └── UserController.java
│   │
│   ├── dao/
│   │   └── FlightJdbcDao.java
│   │
│   ├── entity/
│   │   ├── Booking.java
│   │   ├── Flight.java
│   │   └── User.java
│   │
│   ├── exception/
│   ├── main/
│   ├── repository/
│   └── service/
│
├── src/main/resources/
│   ├── application.properties
│   └── templates/
│
├── src/main/webapp/
│   └── WEB-INF/
│       └── views/
│           ├── index.jsp
│           ├── register.jsp
│           ├── login.jsp
│           ├── dashboard.jsp
│           ├── search-flights.jsp
│           ├── flight-results.jsp
│           ├── booking.jsp
│           ├── booking-success.jsp
│           ├── my-bookings.jsp
│           ├── admin-dashboard.jsp
│           └── add-flight.jsp
│
├── database.sql
├── pom.xml
└── README.md
```

## 🗄️ Database Configuration

**Database Name:** `airline_reservation_advanced`

The project uses MySQL with the following main tables:

- **users:** Stores user registration and role information.
- **flights:** Stores flight details, ticket prices, and seat availability.
- **bookings:** Stores passenger details, booking references, reservation dates, and booking status.

### Database Setup

1. Open MySQL Workbench or MySQL Command Line.
2. Open the `database.sql` file.
3. Execute the SQL script.
4. The database and required tables will be created.
5. Sample flight records will also be inserted.

### Configure application.properties

Update your MySQL credentials in:

`src/main/resources/application.properties`

```properties
spring.application.name=AirlineReservationAdvanced

server.port=8082

spring.datasource.url=jdbc:mysql://localhost:3306/airline_reservation_advanced
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.mvc.view.prefix=/WEB-INF/views/
spring.mvc.view.suffix=.jsp
```

Replace the username and password with your MySQL credentials.

## ⚙️ How to Run the Project

### Prerequisites

Make sure you have installed:

- Java JDK 17 or above
- MySQL Server
- Eclipse IDE / Spring Tool Suite / IntelliJ IDEA
- Apache Maven

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/AirlineReservationAdvanced.git
```

### Step 2: Open the Project

Import the project into Eclipse, Spring Tool Suite, or IntelliJ IDEA as an existing Maven project.

### Step 3: Configure MySQL

- Create the database using `database.sql`.
- Update your database username and password in `application.properties`.

### Step 4: Run the Application

Run the main Spring Boot application:

`AirlineReservationApplication.java`

Alternatively, use the terminal:

```bash
mvn spring-boot:run
```

### Step 5: Open in Browser

```text
http://localhost:8082/
```

Register as a new user and log in to access the flight reservation features.

## 🔑 Admin Access

To configure an existing registered account as an administrator, execute the following SQL query:

```sql
USE airline_reservation_advanced;

UPDATE users
SET role = 'ADMIN'
WHERE email = 'admin@gmail.com';
```

Register the account with that email first if it does not already exist.

Log in using that account to access the Admin Dashboard.

## 🔄 Application Workflow

1. User visits the Airline Reservation System.
2. User registers and logs into the application.
3. User searches for flights by entering source, destination, and departure date.
4. The system displays matching available flights.
5. User selects a flight and enters passenger details.
6. The system validates passenger information and seat availability.
7. The booking is confirmed and a unique booking reference is generated.
8. User can view booking history and cancel eligible reservations.
9. The administrator manages flights and monitors bookings through the Admin Dashboard.

## 🎯 Project Objectives

- Develop a web-based airline ticket reservation platform.
- Simplify flight searching and ticket booking.
- Implement user and administrator functionalities.
- Maintain accurate flight seat availability.
- Manage passenger and booking information efficiently.
- Apply Java full-stack development concepts in a real-world application.

## 🔮 Future Enhancements

- Online payment gateway integration.
- Email and SMS booking notifications.
- PDF ticket generation.
- Passenger profile management.
- Advanced flight filtering and sorting.
- Improved security and password encryption.

## 👩‍💻 Author

**Mangamuri Sai Sowmya**


⭐ If you find this project useful, feel free to explore the repository and provide feedback.

**Thank you for visiting my Airline Reservation System project!**
