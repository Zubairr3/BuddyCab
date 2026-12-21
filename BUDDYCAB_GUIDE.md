# BuddyCab project guide

## How I explain it

I’m building BuddyCab, a Java backend for booking cab rides. A customer provides a pickup point, destination and distance. The application picks a random available cab, finds its driver and calculates the fare using the cab’s rate per kilometre. It saves the booking, links it to the customer and driver, and marks the cab unavailable. I’m using this project to learn how a REST request becomes a set of related records in MySQL.

For example, a 12.5 km trip at 16 per km costs 200. The client supplies the distance. The application does not calculate a route or find the nearest driver.

## How the project is organized

The Maven project is `com.example:buddycab:0.0.1-SNAPSHOT`. It targets Java 21 and uses Spring Boot 4.2.0, Spring Web MVC, Spring Data JPA, Hibernate, MySQL Connector/J and Lombok. The entry point is `com.example.buddycab.BuddycabApplication`.

Under `src/main/java/com/example/buddycab`, each of the four features has a controller, service, repository, entity, request DTO, response DTO and transformer.

| Package | Responsibility |
|---|---|
| controller | Maps HTTP requests and reads path variables, query parameters and JSON |
| dto/request | Defines the input accepted from clients |
| service | Checks business rules and coordinates repository calls |
| repository | Uses JpaRepository, derived queries, Hibernate queries and native SQL |
| model | Defines the four persistent entities and their relationships |
| transformers | Converts requests to entities and entities to responses using Lombok builders |
| dto/response | Defines the fields returned as JSON |
| Enum | Defines Gender and TripStatus |
| exceptions | Defines CustomerNotFoundException, DriverNotFoundException and CabNotAvailableException |

## Data model

| Entity | Fields and relationships |
|---|---|
| Customer | customerId, name, age, email, gender, bookings |
| Driver | driverId, name, age, emailId, gender, bookings, cab |
| Cab | id, cabNumber, cabModel, perKmRate, available |
| Booking | bookingId, pickup, destination, tripDistanceInKm, tripStatus, billAmount, bookedAt, lastUpdateAt |

Customer and Driver each have a one-to-many list of bookings. The booking table holds `customer_id` and `driver_id`. Driver has a one-to-one association with Cab through `driver_info.cab_id`. Booking has no direct cab reference, so the database does not preserve a separate link to the exact cab used for each trip.

Gender values are `Male`, `Female` and `Other`. Trip statuses are `Booked`, `OnGoing`, `Completed` and `Cancelled`. New bookings start at `OnGoing`.

## Running locally

1. Use a JDK compatible with the Java 21 target and Maven. Start MySQL on localhost port 3306 and ensure the database `buddycab_db` exists.
2. Configure local database credentials in `src/main/resources/application.properties` or supply `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD`. Keep real credentials private. Hibernate is configured with `ddl-auto=update`, so use a development database.
3. Run `BuddycabApplication` in IntelliJ or run `mvn spring-boot:run` from the project root. The local base URL is `http://localhost:8080`.

## Testing the full flow in Postman

Use POST with Body → raw → JSON and `Content-Type: application/json`. These requests write to the database. Use fresh email addresses when repeating the example.

### 1. Create a customer

`POST /customer/add`

```json
{"name":"Asha","age":25,"email":"asha@example.com","gender":"Female"}
```

The customer response returns name, age and email. Look up the generated customer ID in the customer table using the email address because the response omits the ID.

### 2. Create a driver

`POST /driver/add`

```json
{"name":"Ravi","age":32,"emailId":"ravi@example.com","gender":"Male"}
```

Use the returned `id` in the next URL. Notice that drivers use `emailId` and customers use `email`.

### 3. Register the driver's cab

`POST /cab/add/cab/driver/{driver}` — replace `{driver}` with the driver ID.

```json
{"cabNumber":"TS09AB1234","cabModel":"Sedan","perKmRate":16}
```

The cab starts available. Registration checks that the driver exists and has no assigned cab. The response includes the driver.

### 4. Book a ride

`POST /booking/add/customer/{cId}` — replace `{cId}` with the customer ID, for example `4`.

```json
{"pickup":"Hyderabad","destination":"Secunderabad","tripDistanceInKm":12.5}
```

The service checks the customer, selects an available cab using `order by rand() limit 1`, and finds the driver by cab ID. The method named `DriverRepository.getDriverById` actually filters on `cab_id`. The transformer calculates `billAmount = tripDistanceInKm × perKmRate`. The service saves the booking, adds it to both booking lists, marks the cab unavailable and saves the customer, cab and driver.

The intended response includes pickup, destination, distance, status, bill amount, timestamps, customer and cab. The cab contains the driver. Expect a bill of 200 only if the selected cab charges 16 per km. With several available cabs the selection can vary. Verify both foreign keys and the cab availability in MySQL after a successful request.

## All seven GET endpoints

| Request | Result |
|---|---|
| `/customer/get/customer-id/4` | Customer with ID 4 |
| `/customer/get/gender/Female` | Customers matching gender |
| `/customer/get?gender=Female&age=25` | Exact gender and age using a derived query |
| `/customer/get-by-gender-age%3E?gender=Female&age=25` | Matching customers older than 25 using HQL. The controller path ends in a literal `>` |
| `/customer/get-sql?gender=Female&age=25` | Matching customers older than 25 using native SQL |
| `/driver/get-driver-id/1` | Driver with ID 1 |
| `/driver/get-driver-by-gender?gender=Male` | Drivers matching gender |

## Current status and limitations

- The reported error on `POST /booking/add/customer/4` remains unconfirmed. The route and customer lookup responded during an earlier check. Record the exact request, response status, response body and relevant exception before diagnosing it. Remove secrets and personal information from logs.
- The current code saves each entity separately. A later failure can leave earlier writes in place. Two concurrent requests can select the same cab. There is no service-level transaction or cab locking.
- No endpoint completes or cancels trips or releases a cab. The status enum alone does not implement these actions.
- Request validation and centralized exception handling are missing. The API does not return the generated booking ID. Money uses double.
- The project contains a Spring Boot context test in `BuddycabApplicationTests.java`. It does not exercise a booking. The latest changes have not been verified end to end.

## Prompt for another AI

I’m learning Java and Spring Boot through a video course. Use this BuddyCab guide and the current source files as context. Explain issues in beginner-friendly language and cite only official documentation for technical claims. Show the exact file, method, cause, smallest relevant change and how to test it. I have learned repository save() calls and have not yet covered @Transactional. Explain what I can do with my current approach and where its limits matter. Keep my existing structure unless I ask for a redesign. Ask for missing evidence before claiming a specific cause for the booking error. Do not assume customer 4 or an available cab exists in a different database.

## Maven setup and build

This workspace cannot write Maven's default repository at `C:\.m2\repository`. The project includes `.maven-settings.xml`, which sets the artifact repository to the project directory at `.m2repo`. Always pass this settings file to Maven:

```powershell
mvn -s .maven-settings.xml -DskipTests compile
mvn -s .maven-settings.xml spring-boot:run
```

On macOS/Linux, use the same commands with `mvn` if Maven is installed. The Maven wrapper can also be run as `./mvnw -s .maven-settings.xml ...`; on Windows use `./mvnw.cmd -s .maven-settings.xml ...`. The first build needs internet access to download dependencies into `.m2repo`. Java 21 is the project target; check `java -version` if the compiler reports a Java release mismatch.

## Interview demo: complete browser booking flow

### Before the demo

1. Start MySQL and make sure the database user/password match your environment variables. The application can create `buddycab_db` through the JDBC URL setting.
2. Open a terminal in the project root. On Windows, set credentials for the current terminal session (replace values with your local credentials):

```powershell
$env:SPRING_DATASOURCE_USERNAME = 'root'
$env:SPRING_DATASOURCE_PASSWORD = 'your-local-password'
mvn -s .maven-settings.xml spring-boot:run
```

3. Wait until the Spring Boot startup log says the application started and Hikari reports a database connection. Open `http://localhost:8080/` in a browser. No email settings are needed for this demo.

### Demo steps

1. In **Create a customer**, enter a name, age, gender and a unique email, then submit. Explain that JavaScript sends JSON to `POST /customer/add`. The response contains the generated customer ID, which JavaScript fills into the booking form.
2. In **Register a driver**, enter driver details and submit. Explain that `POST /driver/add` returns the generated driver ID.
3. In **Register the cab**, enter the driver ID already filled in, a plate number, model and a per-kilometre rate such as `16`. Submit. The browser calls `POST /cab/add/cab/driver/{driverId}`. This associates an available cab with that driver.
4. In **Book a cab**, enter pickup, destination and distance such as `12.5 km`. The customer ID is already filled in. Submit. The browser calls `POST /booking/add/customer/{customerId}`. The booking service finds the customer, picks an available cab, finds its driver, calculates `12.5 � 16 = 200`, saves the booking and marks the cab unavailable. The result card displays the returned status and fare.
5. Point out that repeating booking with the same one-cab setup may show �Cab Not Available�: the booking correctly made that cab unavailable. Register another driver and cab before a second booking.

### How to describe the layers

The page is three static files: HTML defines the forms, CSS styles the page, and JavaScript uses `fetch()` to call the REST API. Spring controllers map URLs and JSON to Java methods. Services apply the rules and coordinate work. Repositories talk to MySQL through JPA. Transformers map between request/response DTOs and entities. The booking response returns the fare, status, customer and assigned cab/driver.

## Verification note

The Maven build was verified with `mvn -s .maven-settings.xml -DskipTests compile`. The complete REST flow was also exercised against the local MySQL service: create customer, create driver, register cab, then book a 12.5 km ride at 16 per km. It returned status `OnGoing` and fare `200.0`. This verifies the application/API flow; it is not an automated browser test.
