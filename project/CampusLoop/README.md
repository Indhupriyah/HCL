# CampusLoop

A campus-exclusive second-hand marketplace designed for
students of Bannari Amman Institute of Technology (BIT).

## Overview

CampusLoop enables students to buy and sell pre-owned
products within their college community. Transactions
and payments take place offline on campus.

## Features

- Student registration and login
- College email domain validation
- BCrypt password hashing
- Session-based authentication and CSRF protection
- Product listing and image upload
- Product search, filtering and pagination
- Category management
- Purchase requests and reservations
- Offline exchange confirmation
- Responsive marketplace interface

## Technology Stack

| Layer | Technology |
|-------|------------|
| Frontend | HTML, CSS, JavaScript |
| Backend | Java 21, Spring Boot |
| Database | MySQL 8 |
| ORM | Spring Data JPA, Hibernate |
| Connectivity | JDBC |
| Security | Spring Security, BCrypt |
| Build Tool | Maven |
| API | REST |

## Architecture

Frontend -> REST Controller -> Service ->
Repository -> Hibernate/JDBC -> MySQL

## Local Setup

Prerequisites:

- Java 21
- MySQL 8
- Maven or Maven Wrapper

Create the database:

    CREATE DATABASE campusloop;

Set your database credentials in the terminal:

    export DB_USERNAME=root
    read -s DB_PASSWORD
    export DB_PASSWORD

Run the application:

    ./mvnw spring-boot:run

Open:

    http://localhost:8080

## Project Status

Core marketplace implemented.
End-to-end verification is pending.

## Planned Enhancements

- Professional SVG icons
- Improved marketplace UI
- Wishlist and favourites
- Admin dashboard
- Listing reports
- In-app notifications
- Google OAuth and email verification
- Buyer and seller reviews
- Private messaging

## Current Limitations

- Email ownership verification is pending.
- Payments and product exchanges take place offline.
- Product images are stored locally.
- Production deployment is pending.

