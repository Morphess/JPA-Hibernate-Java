# JPA Hibernate Java Homework

This project demonstrates basic work with **JPA/Hibernate** and **PostgreSQL**.

## Description

The application contains two entity classes:

- `Student`
- `Homework`

A student can have many homework records. The relationship is implemented using JPA annotations:

- `@OneToMany`
- `@ManyToOne`

The project also includes a generic DAO interface and its implementation for working with `Student` entities.

## Technologies

- Java 17
- Maven
- JPA
- Hibernate
- PostgreSQL
- JUnit 5

## Project Structure

```text
src/main/java/org/example
├── dao
│   ├── GenericDao.java
│   └── StudentDao.java
├── entity
│   ├── Student.java
│   └── Homework.java
└── Main.java

src/main/resources/META-INF
└── persistence.xml
```

## Database Configuration

Database connection settings are configured in:
```
src/main/resources/META-INF/persistence.xml
```

### Before running the project, create a PostgreSQL database:
```
CREATE DATABASE hillel_jpa;
```
### How to Run Tests
```
mvn test
```
### How to Run Application
```
mvn clean compile exec:java
```

## Result

After running the application, Hibernate creates the following tables:

- student
- homework

The program saves a student with homework into the PostgreSQL database.

## Author
Morphes