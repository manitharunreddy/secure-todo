# Maven and pom.xml — Secure Todo

## 1. Maven and Maven Wrapper
Maven manages dependencies and executes build lifecycle phases. `pom.xml` is its project configuration, roughly comparable to package.json plus build configuration in Node.js. Maven caches artifacts in `~/.m2/repository` rather than a project-local node_modules directory.

```powershell
mvn compile
.\mvnw.cmd compile
```
The wrapper reads `.mvn/wrapper/maven-wrapper.properties`, obtains the configured Maven distribution if necessary, and executes it. `mvnw` is for Unix-like shells; `mvnw.cmd` is for Windows. A compatible JDK is still required. Retain wrapper files in Git.

## 2. XML declaration and schema
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
 xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
 xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
 <modelVersion>4.0.0</modelVersion>
</project>
```
This illustrative fragment is not a complete buildable POM. XML declaration identifies XML version and encoding. The namespace identifies Maven's vocabulary; xsi declares a prefix for schema-instance attributes. schemaLocation associates the namespace with an XSD, which defines structural rules and supports IDE validation and completion. Maven parses its model independently of downloading an XSD on every build. modelVersion is the POM format version, not the Maven executable version.

## 3. Parent POM
```xml
<parent>
 <groupId>org.springframework.boot</groupId>
 <artifactId>spring-boot-starter-parent</artifactId>
 <version>4.2.1</version>
 <relativePath/>
</parent>
```
The version above is taken from our supplied POM. The parent provides inherited dependency management, compiler defaults and plugin configuration. Maven coordinates are groupId, artifactId and version (GAV). Empty relativePath disables the default ../pom.xml lookup. Maven resolves the parent by coordinates. Maven combines parent and child configuration into an effective POM.

```powershell
mvn help:effective-pom
```
Without the parent, Spring Boot can still be used, but dependency management (for example through a BOM import) and build configuration must be supplied separately. Node.js has no direct equivalent to parent POM inheritance.

## 4. Project coordinates and metadata
```xml
<groupId>com.securetodo</groupId>
<artifactId>secure-todo</artifactId>
<version>0.0.1-SNAPSHOT</version>
<name>Secure Todo</name>
<description>Secure personal todo REST API using Spring Boot</description>
<url>https://github.com/manitharunreddy/secure-todo</url>
```
Group ID identifies a logical namespace, artifact ID identifies a module, and version identifies its revision. Reverse-domain naming is conventional. Java package `com.securetodo.backend` organizes classes and is technically independent of Maven coordinates. SNAPSHOT means a development artifact can change under the same declared version; remote snapshots can use timestamped builds. Release versions are intended to be immutable. Semantic versioning is a convention, not enforced by Maven. Default JAR name: `secure-todo-0.0.1-SNAPSHOT.jar`.

Optional licenses, developers and SCM metadata describe licensing, contributors and source control. SCM connection, developerConnection, tag and url can support release tooling; they do not automatically push Git commits. No license is selected by this guide.

## 5. Properties
```xml
<properties>
 <java.version>17</java.version>
</properties>
```
Properties are reusable build configuration values referenced using `${property.name}`. The Spring Boot parent uses java.version to configure the compiler release. With release 17, javac targets Java 17 language/API compatibility and bytecode. A JDK 21 can target 17, but JDK 17 cannot target 21. Changing a property does not install a JDK. Maven properties are not automatically Java runtime system properties. Java reads environment variables using System.getenv(); Maven can reference them using `${env.NAME}`.

```powershell
mvn help:evaluate "-Dexpression=java.version" -q -DforceStdout
```
Expected value: 17. Node.js engines declares runtime compatibility but does not perform equivalent Java compilation.

## 6. Dependencies, starters and BOM
A direct dependency is declared in our POM; a transitive dependency is introduced by another dependency. Starters group related libraries. Auto-configuration is a separate mechanism that configures components based on available libraries and settings.

| Direct dependency | Purpose | Approximate Node.js equivalent |
|---|---|---|
| spring-boot-starter-data-jpa | Repositories, ORM and database access | TypeORM |
| spring-boot-starter-security | Authentication and authorization | Passport and middleware |
| spring-boot-starter-validation | Input validation | Joi/Zod |
| spring-boot-starter-webmvc | REST APIs and embedded server | Express and Node HTTP |
| mysql-connector-j | JDBC MySQL driver | mysql2 |

A BOM (Bill of Materials) centralizes dependency versions. Our parent inherits Spring Boot dependency management. `dependencyManagement` controls versions and other dependency metadata; `dependencies` declares actual dependencies. Management alone does not add libraries. Maven resolves conflicts generally by nearest definition, then first declaration at equal depth, subject to dependency management.

| Scope | Main compile | Main runtime | Test |
|---|---|---|---|
| compile (default) | Yes | Yes | Yes |
| runtime | No | Yes | Yes |
| test | No | No | Yes |
| provided | Yes | No | Yes |
| system | Yes | No | Yes |
| import | BOM import only | — | — |

Provided expects an external runtime provider; system references a local JAR and is discouraged. Import is used with type pom in dependencyManagement. MySQL Connector/J has runtime scope because code can compile against standard JDBC interfaces without importing driver-specific classes.

```powershell
mvn dependency:tree
mvn dependency:resolve
```
Maven resolves coordinates and dependency metadata, checks its local cache and downloads missing artifacts from configured repositories (Central by default), then constructs classpaths for build tasks.

### Verified dependency tree
The supplied `mvn dependency:tree` output reported BUILD SUCCESS in 2.574 seconds on 2026-12-29. Selected resolved versions from that output:

| Library | Version | Role |
|---|---|---|
| Hibernate ORM | 7.4.18.Final | ORM and SQL generation |
| Spring Data JPA | 4.2.1 | Repository abstraction |
| HikariCP | 7.1.0 | Connection pool |
| Jakarta Persistence | 3.2.0 | Persistence API |
| Spring Security | 7.2.1 | Security |
| Hibernate Validator | 9.1.6.Final | Validation |
| Tomcat | 11.0.30 | Embedded server |
| Jackson Databind | 3.1.9 | JSON conversion |
| MySQL Connector/J | 26.10.0 | JDBC driver |

Conceptual request flow: client → Tomcat → security filters → MVC/controller and validation → service → repository → Hibernate → pooled JDBC connection → MySQL. This is the planned architecture, not an already verified API.

## 7. Testing dependencies (deferred)
The generated JPA, security, validation and Web MVC test starters use test scope. JUnit runs tests, Mockito mocks dependencies, AssertJ provides assertions, and MockMvc tests MVC endpoints. Keep the generated test dependencies and class. Automated test implementation and execution are excluded from the current scope; manual Postman verification remains required.

## 8. Build plugin and lifecycle
```xml
<build>
 <plugins>
  <plugin>
   <groupId>org.springframework.boot</groupId>
   <artifactId>spring-boot-maven-plugin</artifactId>
  </plugin>
 </plugins>
</build>
```
Dependencies provide libraries; plugins execute build tasks. The Spring Boot plugin provides run and executable JAR repackaging goals. Its version/configuration is inherited. Without it, ordinary compilation and JAR packaging remain possible but Boot repackaging and run goals are lost.

Default lifecycle (selected phases): validate → compile → test → package → verify → install → deploy. Earlier phases execute when a later phase is requested. clean is a separate lifecycle. install places the artifact in the local repository; deploy publishes to a configured remote Maven repository, not an application server.

```powershell
mvn compile
mvn spring-boot:run
mvn package "-DskipTests"
java -jar target/secure-todo-0.0.1-SNAPSHOT.jar
```
-DskipTests skips test execution but still compiles tests. -Dmaven.test.skip=true also skips test compilation. An executable Boot JAR normally contains META-INF/MANIFEST.MF, BOOT-INF/classes, BOOT-INF/lib and launcher classes. A compatible Java runtime is still needed. Do not run the application until database configuration is ready.

## 9. Current verification status
- Main compilation: BUILD SUCCESS, release 17, 7.470 seconds.
- Dependency tree: BUILD SUCCESS, 2.574 seconds.
- Application startup, database connectivity, API execution and executable JAR packaging: pending.
- Automated tests: deferred by project scope.
- Generated target/ files must not be committed.

This guide records the supplied project configuration and command outputs; it does not claim independent runtime or security verification.


| Maven and POM Guide | [Read Guide](docs/maven-and-pom-guide.md) |