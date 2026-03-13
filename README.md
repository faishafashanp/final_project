# Consultant Booking System API

This project is a **Spring Boot REST API** designed to manage a consultant booking system.  
The system allows consultants to create consultation slots, customers to book available slots, and admins to monitor the entire system activity.

The API implements **role-based authorization and JWT authentication** to ensure secure access to the system.

---

# Tech Stack

Backend
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate

Database
- MySQL

Libraries
- Lombok
- JWT (JSON Web Token)
- Redis (Token Blacklist)

Tools
- Maven
- Postman
- Git & GitHub

---

# Business Flow

1. Consultant creates available consultation slots.
2. Customers view available slots.
3. Customers create bookings for selected slots.
4. Customers proceed with payment for the booking.
5. Booking status is updated based on payment.
6. Admin monitors all bookings, slots, and payments.

Business Flow Summary

Consultant → Create Slot  
Customer → Book Slot → Payment  
Admin → Monitor System

---

# Role Based Authorization

The system supports three user roles.

Admin
- Activate / deactivate consultants
- View all bookings
- View all slots
- View all payments

Consultant
- Create consultation slots
- View own slots
- View bookings related to their slots

Customer
- Create bookings
- Make payments
- View personal bookings

Access control example

/auth/** → Public  
/slots/** → CONSULTANT  
/bookings/** → CUSTOMER  
/admin/** → ADMIN  

---

# System Flow

The system follows a layered architecture and uses JWT authentication.

Client Request  
↓  
Security Filter Chain  
↓  
JWT Authentication Filter (validate token)  
↓  
Spring Security Authorization  
↓  
Controller (Handle HTTP Request)  
↓  
Service Layer (Business Logic)  
↓  
Repository Layer (Database Access)  
↓  
Database  
↓  
Response returned to Client

---

# Logging

Logging is implemented in the **service layer** to track important system activities.

Examples of logged events:

- Booking attempts
- Successful booking creation
- Booking failures (e.g. slot already booked)

Log levels used:

INFO  
Used to record normal system operations.

WARN  
Used to record unexpected situations such as booking conflicts.

ERROR  
Used to record system errors.

---

# Token Blacklist (Redis)

To improve security, the system implements **token blacklist using Redis**.

When a user logs out:

1. The JWT token is added to the Redis blacklist.
2. Any future request using that token will be rejected.
3. This prevents the reuse of invalidated tokens.

Flow of logout security:

User Logout  
↓  
Token stored in Redis Blacklist  
↓  
JwtAuthenticationFilter checks Redis  
↓  
If token exists → request is rejected

This mechanism ensures that logged-out tokens cannot be reused.

---

# API Endpoints

Authentication

POST /auth/register  
POST /auth/login  
POST /auth/logout  

Consultant

POST /slots  
GET /slots  

Customer

POST /bookings  
GET /bookings  
POST /payments  

Admin

GET /admin/bookings  
GET /admin/slots  
GET /admin/payments  

---

# Author

Faisha Fasha Natasya Putri

GitHub = https://github.com/faishafashanp

Linkedin = www.linkedin.com/in/faishafasha
