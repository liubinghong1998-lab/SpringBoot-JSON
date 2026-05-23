# SpringBoot-JSON SQL Project

This project uses Spring Boot 4.0.6, Java 21, H2 Database, and your uploaded SQL files.

## Required main Java path

The Java files are placed here:

```text
SpringBoot-JSON\src\main\java\com\sqlproject\sql
```

The main application file is:

```text
SpringBoot-JSON\src\main\java\com\sqlproject\sql\SqlApplication.java
```

## SQL files

Your SQL files are placed here:

```text
SpringBoot-JSON\src\main\resources\schema.sql
SpringBoot-JSON\src\main\resources\data.sql
```

`schema.sql` creates the `restaurants` table.

`data.sql` inserts the starter restaurant rows.

## Dependencies used

- Spring Web
- Spring JDBC
- H2 Database
- Spring Boot DevTools
- Spring Boot Starter Test

This project uses JDBC instead of JPA so the Java code directly reads from your SQL table.

## How to run

Open PowerShell in the parent folder and go into the project folder:

```powershell
cd SpringBoot-JSON
```

Then run the included Maven wrapper:

```powershell
.\mvnw.cmd spring-boot:run
```

You can also try this, but `mvnw.cmd` is the safest command on Windows PowerShell:

```powershell
.\mvnw spring-boot:run
```

If you already installed Maven globally, this also works:

```powershell
mvn spring-boot:run
```

## Browser pages

After the app starts, open:

```text
http://localhost:8080
```

Other endpoints:

```text
http://localhost:8080/api/restaurants
http://localhost:8080/data
http://localhost:8080/h2-console
```

## H2 console login

Use this information:

```text
JDBC URL: jdbc:h2:mem:restaurantdb
User Name: sa
Password: leave empty
```

## Important files explained

### pom.xml

Defines the Spring Boot version, Java version, and project dependencies.

### application.properties

Sets up the H2 database and tells Spring Boot to run `schema.sql` and `data.sql` when the app starts.

### SqlApplication.java

The main file that starts the Spring Boot app.

### Restaurant.java

A Java record that represents one restaurant row from the SQL table.

### NewRestaurantRequest.java

A Java record used when the browser sends new restaurant data with POST.

### RestaurantRepository.java

Uses `JdbcTemplate` to read and insert restaurant data from the SQL database.

### RestaurantController.java

Creates the JSON endpoint `/api/restaurants`, the individual endpoint `/api/restaurants/{id}`, the POST endpoint, and the plain text endpoint `/data`.

### HomeController.java

Creates the home page at `/`. The page fetches JSON data from `/api/restaurants` and displays it in a table.

### RestaurantNotFoundException.java

Returns a 404 error when a requested restaurant ID does not exist.

### BadRestaurantRequestException.java

Returns a 400 error when POST data is missing or invalid.


H2 Console note for Spring Boot 4.0.6:
Spring Boot 4 requires the org.springframework.boot:spring-boot-h2console dependency for /h2-console.
If /h2-console shows a 404 No static resource h2-console error, check that pom.xml contains spring-boot-h2console and then restart the app.


LOGIN / SECURITY FILE
---------------------
src/main/java/com/sqlproject/sql/SecurityConfig.java
This file adds Spring Security login to the app. It creates one in-memory admin user:
Username: TestAdmin
Password: @Admin404

It also keeps the H2 console working with Spring Security by allowing same-origin frames and disabling CSRF for this simple classroom/demo project.
