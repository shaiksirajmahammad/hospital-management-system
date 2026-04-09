# Hospital Management System

## Overview

The **Hospital Management System** is a backend application built using **Java and Spring Boot** that manages core hospital operations such as patient records, doctor information, and appointment scheduling.
The system exposes RESTful APIs and demonstrates secure backend development using **JWT Authentication and OAuth2 login**.

---

## Features

* Patient registration and management
* Doctor management
* Appointment scheduling
* Secure authentication using **JWT**
* OAuth2 login using **Google and GitHub**
* RESTful API architecture
* Database integration with **PostgreSQL**

---

## Tech Stack

* **Java**
* **Spring Boot**
* **Spring Security**
* **JWT Authentication**
* **OAuth2 (Google, GitHub)**
* **PostgreSQL**
* **Maven**

---

## Project Structure

```
HospitalManagementSystem
 ┣ src/main/java
 ┃ ┣ controller
 ┃ ┣ service
 ┃ ┣ repository
 ┃ ┣ model
 ┃ ┗ security
 ┣ src/main/resources
 ┃ ┣ application.properties
 ┃ ┗ static/templates
 ┣ pom.xml
 ┗ README.md
```

---

## Setup Instructions

### 1. Clone the repository

```
git clone https://github.com/shaiksirajmahammad/hospital-management-system.git
```

### 2. Navigate to project

```
cd hospital-management-system
```

### 3. Configure database

Update `application.properties` with your database credentials.

### 4. Run the application

```
mvn spring-boot:run
```

---

## API Examples

### Create Patient

```
POST /api/patients
```

### Get All Patients

```
GET /api/patients
```

### Schedule Appointment

```
POST /api/appointments
```

---

## Security

* JWT based authentication
* OAuth2 login integration (Google, GitHub)
* Secure REST endpoints

---

## Future Improvements

* Frontend integration
* Role-based access control
* Doctor availability scheduling
* Admin dashboard

---

## Author

**Siraj Mahammad**

GitHub: https://github.com/shaiksirajmahammad
