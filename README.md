# Event Management System - Aditya Gadhvi Concert

A Spring Boot web application for managing event registrations and ticket bookings for a concert experience. The system allows users to view event details, fill out a booking form, and receive confirmation upon successful registration.

## Overview

This project is built using **Spring Boot and Thymeleaf** following the **MVC (Model-View-Controller)** architecture. It demonstrates server-side rendering, form handling, validation, and structured backend design for a real-world event booking workflow.

## Features

- View event details (concert information)
- Book event tickets via form submission
- Input validation for user details
- Clean MVC-based architecture
- Server-side rendering using Thymeleaf
- Basic workflow simulation of an event booking system

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- Thymeleaf
- HTML/CSS
- Spring Validation (Jakarta Validation)
- Maven

## Project Structure

- Model - Represents event/booking data
- View - Thymeleaf HTML templates
- Controller - Handles HTTP requests and business flow
  
Flow:

User → Controller → Model → View (Thymeleaf)

## Project Structure

src/
├── main/
│   ├── java/
│   │   └── com.eventmanagement/
│   │       ├── controller/
│   │       ├── beans/
│   │       └── EventManagementApplication.java
│   │
│   └── resources/
│       ├── templates/
│       │   ├── RootPage.html
│       │   ├── AddTicket.html
│       │   ├── ViewTicket.html
│       └── application.properties

## Screenshots

### Home Page
![Home Page](images/home.png)

### Booking Form
![Booking Form](images/booking-form.png)

### Form-filled
![Form-filled](images/form-filled.png)

### View Tickets
![View Tickets](images/view-tickets.png)

## Installation

- **Clone the repository**
  git clone https://github.com/YOUR-USERNAME/Event-Management-System.git
  
- **Navigate into the project**
  cd Event-Management-System

- **Run using Maven**
  mvn spring-boot:run

- **Open in browser**
  http://localhost:8080

## Future Improvements

- Add database integration (MySQL / PostgreSQL)
- Implement user authentication (Login/Register)
- Add admin dashboard for event management
- Convert into REST API backend
- Add payment gateway simulation
- Improve UI with Bootstrap or React frontend
- Store bookings permanently instead of in-memory data

- ## Project Highlights

- Demonstrates MVC architecture using Spring Boot
- Implements form handling with validation
- Uses Thymeleaf for dynamic server-side rendering
- Simulates real-world event ticket booking workflow
- Clean separation of concerns between layers
