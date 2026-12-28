# Secure Todo — Spring Boot Project Creation

This guide records the initial backend setup for a personal to-do REST API. Users will register, log in and manage only their own tasks. Authentication and CRUD are planned, not implemented yet.

## 1. Prerequisites

- Windows 11 and IntelliJ IDEA
- Eclipse Temurin JDK 17.0.21 (`java -version`, `javac -version`)
- Apache Maven 3.10.3 (`mvn -version`)
- Git repository `secure-todo`, cloned locally
- MySQL Docker container on port 3306 (confirmed by developer)

## 2. Open Spring Initializr

Visit https://start.spring.io/. Spring Initializr generates a starter project based on selected settings. It is comparable to a JavaScript project scaffolding tool such as `npm create vite@latest`. It generates configuration and source files, rather than installing all dependencies immediately.

## 3. Select project settings

| Setting | Selected value | Why |
|---|---|---|
| Project | Maven | Standardized build and dependency management through `pom.xml` |
| Language | Java | Our backend learning language |
| Spring Boot | 4.2.1 | Non-SNAPSHOT release shown in the Initializr session; build verification pending |
| Group | `com.securetodo` | Project-specific Maven namespace |
| Artifact | `secure-todo` | Maven artifact identifier and basis of build filename |
| Package name | `com.securetodo.backend` | Root Java package for application classes |
| Packaging | JAR | Standalone executable Spring Boot application |
| Configuration | Properties | Simple key-value configuration |
| Java | 17 | Matches installed JDK and selected compilation target |

### Maven vs Gradle
Maven uses XML (`pom.xml`) and standard lifecycle phases such as compile, test and package. Gradle uses Groovy or Kotlin build scripts and offers a customizable task model. Maven resolves direct and transitive dependencies from repositories, caches them locally and builds the application. It is comparable to npm plus build and test tooling. `pom.xml` is roughly analogous to `package.json`.

### Language
Java, Kotlin and Groovy can target the JVM. Java is chosen to learn its syntax, type system and Spring ecosystem directly.

### Spring Boot version
A SNAPSHOT is a development build that can change. Prefer a released version for reproducibility. The selected 4.2.1 and Java 17 combination was offered by the Initializr interface; successful dependency resolution and compilation still need verification.

### Group, artifact and package
The group and artifact identify a Maven project (together with its version). A Java package organizes classes and avoids naming collisions. The group resembles an npm organization scope, while the artifact resembles the package name. The package declaration `package com.securetodo.backend;` corresponds to directories under `src/main/java/com/securetodo/backend/`. Spring Boot normally scans components in the main application class's package and its subpackages.

### JAR vs WAR
JAR means Java Archive; WAR means Web Application Archive. A Spring Boot executable JAR packages compiled classes, resources and dependencies, including an embedded web server when using Spring Web. WAR is commonly deployed to an external servlet container, although executable WARs are also possible. A built executable JAR can be launched using `java -jar <filename>.jar`, roughly analogous to `node server.js` for starting an Express application.

### Properties vs YAML
Both formats configure Spring Boot. Properties uses key-value pairs such as `server.port=8080`; YAML expresses nested keys using indentation. Configuration separates settings from application logic, much like environment-based configuration in Node.js. Passwords must not be committed. Use environment variable placeholders such as `${DB_PASSWORD}` when database configuration is implemented.

### Java version
Selecting Java 17 configures the generated project to target that Java version. The JDK includes the compiler (`javac`) and runtime tools. The compiler turns Java source into bytecode, which the JVM executes.

## 4. Add dependencies

Click **Add Dependencies** (Ctrl+B). Search for and select each of the following:

| Dependency | Purpose | Node.js comparison |
|---|---|---|
| Spring Web | REST endpoints, HTTP handling, JSON conversion, embedded Tomcat | Express.js |
| Spring Data JPA | Repository abstractions and persistence | TypeORM repositories |
| MySQL Driver | MySQL-specific JDBC communication | mysql2 |
| Validation | Declarative request constraints | Joi, Zod |
| Spring Security | Authentication, authorization and security filters | Authentication and authorization middleware |

### Spring Web
Tomcat receives HTTP requests. Spring MVC's DispatcherServlet coordinates routing to controller methods, and message converters serialize returned objects to JSON. Without a web stack, these HTTP features are not automatically provided.

### Spring Data JPA
JPA is a persistence specification; Hibernate implements it. Spring Data JPA builds repository abstractions over JPA. A repository method such as `save()` can persist an entity without manually writing its INSERT statement. Hibernate handles mapping and SQL generation, while JDBC and a database driver communicate with the database. Without Spring Data JPA, we could use JPA or JDBC directly but would write more persistence code.

### MySQL Driver
Connector/J implements JDBC communication for MySQL. It sends database commands and receives results using the MySQL protocol. Without a suitable driver, the application cannot connect to MySQL through JDBC.

### Validation
Jakarta Validation annotations such as `@NotBlank`, `@Email` and `@Size` define constraints. Hibernate Validator checks those constraints when validation is triggered (for example, `@Valid` on a controller request body). Invalid request bodies normally produce HTTP 400. Duplicate email checks also require application logic and a database uniqueness constraint.

### Spring Security
Security filters run before controllers and establish authentication and enforce access rules. Authentication answers who the user is; authorization determines what the user can access. We plan BCrypt password hashing, JWT authentication and task ownership checks. Adding the dependency alone does not implement JWT or ownership checks. Default security may require authentication before our custom configuration is added.

## 5. Generate and download

Verify all settings and five dependencies. Click **Generate** (Ctrl+Enter). Save `secure-todo.zip`. The ZIP contains source files, Maven configuration and wrapper scripts; Maven resolves libraries later.

## 6. Extract and paste into the existing repository

1. Extract the downloaded ZIP using Windows File Explorer.
2. Open the extracted project directory containing `pom.xml`.
3. Copy all its contents, including dot-prefixed files and folders.
4. Paste them directly into the existing `secure-todo/backend/` folder.
5. Avoid creating an extra nested `secure-todo` folder inside `backend`.
6. Keep the repository-root README.md and .gitignore intact.

Expected structure:

```text
secure-todo/
├── .git/
├── .gitignore
├── README.md
└── backend/
    ├── .mvn/
    ├── .gitattributes
    ├── .gitignore
    ├── HELP.md
    ├── mvnw
    ├── mvnw.cmd
    ├── pom.xml
    └── src/
        ├── main/
        └── test/
```

The extraction into `backend/` was confirmed visually. Windows may hide file extensions.

## 7. Import into IntelliJ IDEA

1. Return to the existing `secure-todo` project in IntelliJ.
2. Expand `backend` in the Project panel (Alt+1).
3. Right-click `pom.xml` and select **Add as Maven Project**, if available. If already imported, skip this action.
4. Wait for dependency resolution and indexing to finish.
5. Verify the project SDK and Maven Java runtime use Java 17.

IntelliJ reads the POM, resolves the Maven dependency graph, downloads libraries and configures the classpath. The usual shared cache is `%USERPROFILE%\.m2\repository`, unlike per-project `node_modules` directories.

## 8. Generated files and their roles

| File | Purpose |
|---|---|
| `pom.xml` | Maven project metadata, dependencies, plugins and build settings |
| `.mvn/`, `mvnw`, `mvnw.cmd` | Maven Wrapper configuration and launch scripts for reproducible Maven usage |
| `src/main/java/` | Application source code |
| `src/main/resources/` | Application configuration and resources |
| `src/test/` | Automated test source code |
| `.gitignore` | Excludes untracked generated or local files |
| `.gitattributes` | Git file attributes, such as line-ending rules |
| `HELP.md` | Generated starter documentation |

## 9. Document, commit and push

Save this guide as `docs/spring-boot-project-setup.md` in the repository root. Add a link to it from the root README and update the progress checklist only for completed steps. From the repository root:

```bash
git status
git add backend docs/spring-boot-project-setup.md README.md
git diff --cached --stat
git commit -m "feat: scaffold Spring Boot backend and document project setup"
git push
```

Review staged files before committing. Do not include credentials, IDE metadata or generated build output. Commit and push after the Maven import is confirmed.

## 10. Current checkpoint

Project settings and dependencies selected; ZIP extracted into `backend/`. Maven import, build verification, database configuration and application startup remain to be confirmed. Do not start the application yet: the selected JPA dependency requires database configuration for the planned setup. Next lesson: inspect `pom.xml` and explain the generated project structure.
