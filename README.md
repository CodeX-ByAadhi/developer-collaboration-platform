# Developer Collaboration Platform

A developer collaboration platform built using Java, Spring Boot, and MySQL for managing projects, assigning tasks, tracking progress, and organizing team members through a centralized dashboard.

## Features

- Project Management
- Task Assignment
- Team Member Management
- Task Status Tracking
- Project Progress Dashboard
- MySQL Database Integration
- Responsive Bootstrap Interface

## Tech Stack

- Java
- Spring Boot
- MySQL
- Thymeleaf
- Bootstrap
- Maven

## Installation

Create the database:

```sql
CREATE DATABASE developer_collab_db;
```

Update MySQL password in:

```text
src/main/resources/application.properties
```

Run:

```bash
mvn spring-boot:run
```

Open:

```text
http://localhost:8080
```

## Screenshots

### Dashboard
![Dashboard](screenshots/dashboard.jpg)

### Projects
![Projects](screenshots/projects.jpg)

### Tasks and Team Members
![Tasks and Team Members](screenshots/tasks-team-members.jpg)
