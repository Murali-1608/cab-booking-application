# 🚖 Cab Booking Application

A full-stack Cab Booking Application that allows users to book rides, manage drivers and cabs, and track ride status.
The system follows a modern **client–server architecture** using **React for the frontend**, **Spring Boot for the backend**, and **PostgreSQL as the database**.

---

# 📌 Project Overview

This project implements a ride-booking platform where:

• Users can register and book rides
• Drivers can manage ride requests
• Admins can manage cabs and system data

The application demonstrates full-stack development using **REST APIs, JWT authentication, and database integration**.

---

# 🏗️ System Architecture

Frontend → REST API → Backend → Database

React Application
⬇
Spring Boot REST API
⬇
PostgreSQL Database

---

# ⚙️ Tech Stack

## Frontend

* React.js
* JavaScript
* HTML5
* CSS3
* Axios

## Backend

* Java
* Spring Boot
* Spring Security
* JWT Authentication
* Maven

## Database

* PostgreSQL
* JPA / Hibernate

## Tools

* IntelliJ IDEA
* WebStorm
* Postman
* Git
* GitHub

---

# 📂 Project Structure

cab-booking-application

│
├── cab-frontend        (React Frontend)
│
├── cabbooking          (Spring Boot Backend)
│   ├── controller
│   ├── entity
│   ├── repository
│   ├── service
│   ├── security
│   └── config
│
└── README.md

---

# 🔑 Features

## User Features

* User Registration
* Secure Login using JWT
* Book Cab
* View Ride Status

## Driver Features

* Manage Ride Requests
* Update Ride Status

## Admin Features

* Manage Cabs
* Manage Drivers
* Monitor System Data

---

# 🔐 Authentication

The application uses **JWT (JSON Web Token)** for secure authentication.

Authentication flow:

1. User logs in with credentials
2. Server generates a JWT token
3. Token is sent in request headers
4. Backend verifies token before allowing access

---

# 🗄️ Database Design

Main Entities:

User
Ride
Cab
Role

Relationships:

* A user can book multiple rides
* A ride is assigned to a cab
* Roles define system access levels

---

# 🚀 Installation and Setup

## 1️⃣ Clone Repository

git clone https://github.com/YOUR_USERNAME/cab-booking-application.git

---

## 2️⃣ Backend Setup

Open the backend project in **IntelliJ IDEA**

Navigate to:

cabbooking

Run the main file:

CabbookingApplication.java

Backend will start at:

http://localhost:8080

---

## 3️⃣ Frontend Setup

Navigate to:

cab-frontend

Install dependencies:

npm install

Start React server:

npm start

Frontend runs at:

http://localhost:3000

---

## 4️⃣ Database Setup

Install PostgreSQL and create database:

cabbooking

Update credentials inside:

src/main/resources/application.properties

Example configuration:

spring.datasource.url=jdbc:postgresql://localhost:5432/cabbooking
spring.datasource.username=postgres
spring.datasource.password=yourpassword

---

# 📡 API Endpoints

## Authentication

POST /auth/register
POST /auth/login

## Cab Management

GET /api/cabs
POST /api/cabs
DELETE /api/cabs/{id}

## Ride Management

POST /api/rides
GET /api/rides
PUT /api/rides/{id}

---

# 🎥 Demo

Demo video explaining the project implementation and workflow.

(Add your OBS video link here)

Example:

https://drive.google.com/your-demo-link

---

# 📈 Future Improvements

• Real-time ride tracking
• Online payment integration
• Mobile application version
• Live driver location tracking

---

# 👨‍💻 Author

Murali S

GitHub:
https://github.com/Murali-1608

---

⭐ If you like this project, consider giving it a star on GitHub.
