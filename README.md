# Secure Todo - Spring Boot REST API

## 1. Project Overview

Secure Todo is a personal task management backend application built
using Java, Spring Boot, Maven and MySQL.

This project is designed as a step-by-step learning guide for beginners
who want to understand Java backend development from scratch.

## 2. Project Story

A user should be able to:

- Register using an email and password.
- Log in using registered credentials.
- Create personal tasks.
- View their own tasks.
- Update existing tasks.
- Mark tasks as completed.
- Delete tasks.

Each user can access only their own tasks.
Duplicate email registrations will not be allowed.
Passwords will be securely hashed before storing them.

## 3. Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming language |
| Spring Boot | Backend application framework |
| Maven | Dependency management and build automation |
| MySQL | Relational database |
| Spring Data JPA | Database access |
| Hibernate | Object-relational mapping |
| Spring Security | Authentication and authorization |
| JWT | Token-based authentication |
| Postman | REST API testing |
| IntelliJ IDEA | Development environment |
| Git and GitHub | Version control |

## 4. Environment Setup

### 4.1 IntelliJ IDEA

Installed IntelliJ IDEA as our Java development environment.

### 4.2 Java Development Kit (JDK)

Installed Eclipse Temurin JDK 17.0.21.

Verification commands:

    java -version
    javac -version
    echo %JAVA_HOME%

### 4.3 Apache Maven

Installed Apache Maven 3.10.3.

Configured MAVEN_HOME and added its bin directory to PATH.

Verification command:

    mvn -version

### 4.4 Git and GitHub

Created the secure-todo repository and cloned it locally.

## 5. Project Structure

    secure-todo/
    ├── backend/
    └── README.md

## 6. Development Progress

- [x] IntelliJ IDEA installation
- [x] Java JDK installation and verification
- [x] Maven installation and verification
- [x] GitHub repository creation
- [x] Initial project documentation
- [ ] MySQL setup
- [ ] Postman setup
- [ ] Java fundamentals
- [ ] Spring Boot fundamentals
- [ ] Spring Boot project creation
- [ ] Database integration
- [ ] User registration
- [ ] User authentication
- [ ] Todo CRUD APIs
- [ ] Authorization
- [ ] Exception handling
- [ ] API testing

## 7. Documentation Approach

Every meaningful development step will include:

- Concept explanation
- Implementation details
- Beginner-friendly code comments
- Internal execution flow
- Common errors and solutions
- Git commit and push

This documentation will evolve throughout the project.
## 8. Detailed Documentation

This section contains step-by-step learning guides explaining
the concepts, implementation process and internal working
of our backend application.

| No. | Topic | Documentation |
|---|---|---|
| 1 | Spring Boot Project Setup | [Read Guide](docs/spring-boot-project-setup.md) |

## Maven Import and Compilation Verification

The generated Spring Boot project was successfully imported
into IntelliJ IDEA as a Maven module.

### Compilation Command

Navigate to the backend directory and execute:

    cd backend
    mvn compile

### Compilation Result

    Compiling 1 source file with javac
    Release: Java 17
    Output directory: target/classes
    BUILD SUCCESS
    Total time: 7.470 s

### Internal Execution Flow

1. Maven reads pom.xml.
2. Maven resolves the required dependencies.
3. The Java compiler compiles the source code.
4. Compiled bytecode is stored in target/classes.
5. Maven reports BUILD SUCCESS.

The target directory contains generated build files and
is excluded from Git using .gitignore.

Successful compilation does not mean the application
server has started or the database connection is working.

Application startup and database connectivity will be
verified in subsequent steps.
