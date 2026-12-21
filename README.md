# BuddyCab

A beginner-friendly cab booking project built with **Java 21, Spring Boot, Spring Data JPA, MySQL, and plain HTML/CSS/JavaScript**. BuddyCab includes a REST API and a small ride-booking website served directly by Spring Boot.

<p align="center">
  <img src="src/main/resources/static/buddycab-city.jpg" alt="City cab" width="760">
</p>

## What you can do

- Create a customer profile and use its generated ID to request a ride.
- Register a driver and attach a cab to that driver.
- Book a ride by entering pickup, destination, and trip distance.
- Automatically assign a randomly selected available cab with a driver.
- Calculate the fare from the submitted distance and cab's rate per kilometre.
- Browse the API in Swagger UI.

The frontend uses only HTML, CSS, and JavaScript. The JavaScript `fetch()` API sends JSON requests to the Spring controllers; there is no frontend framework or separate frontend server.

## Requirements

- JDK 21 or later
- MySQL 8.x running locally
- Internet access on the first Maven build to download dependencies

## Run locally on Windows

1. Clone this repository and open a terminal in the project folder.
2. Start your MySQL service. Configure the database credentials in the current terminal session (replace the values to match your MySQL setup):

   ```powershell
   $env:SPRING_DATASOURCE_USERNAME = 'root'
   $env:SPRING_DATASOURCE_PASSWORD = 'your-local-password'
   ```

3. Build the application:

   ```powershell
   mvn -s .maven-settings.xml -DskipTests compile
   ```

4. Start BuddyCab:

   ```powershell
   mvn -s .maven-settings.xml spring-boot:run
   ```

5. Open the website at [http://localhost:8080](http://localhost:8080). Open Swagger UI at [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html).

The included `.maven-settings.xml` places Maven's local dependency cache in the project at `.m2repo`. This avoids the default Maven cache path used in the development environment. The cache directory is ignored by Git.

For macOS or Linux, use `./mvnw -s .maven-settings.xml ...` in place of the Windows Maven commands if you do not have Maven installed.

## Try the full browser flow

1. Select **New customer** and create a profile. BuddyCab puts the generated customer ID into the booking form.
2. Select **Driver registration** and create a driver. The generated driver ID is placed into the cab form.
3. Select **Cab registration** and add a cab for that driver. Enter a rate such as `16` per kilometre.
4. Enter pickup, destination, and distance in the main ride form, then select **Find my ride**.
5. The booking response shows the ride status and fare. For example, `12.5 km × 16` returns a fare of `200`.

A successful booking marks its cab unavailable. For another booking, register another available cab and driver.

## Main API routes

| Method | Route | Purpose |
|---|---|---|
| `POST` | `/customer/add` | Create a customer |
| `POST` | `/driver/add` | Create a driver |
| `POST` | `/cab/add/cab/driver/{driverId}` | Register a cab for a driver |
| `POST` | `/booking/add/customer/{customerId}` | Book a ride |
| `GET` | `/customer/get/customer-id/{id}` | Find a customer by ID |
| `GET` | `/driver/get-driver-id/{id}` | Find a driver by ID |

See Swagger UI for request schemas and the other customer and driver search endpoints.

## How it is organized

```text
src/main/java/com/example/buddycab/
├── controller/    HTTP routes
├── service/       Booking and registration rules
├── repository/    Spring Data JPA database access
├── model/         Customer, Driver, Cab, and Booking entities
├── dto/           Request and response objects
├── transformers/  DTO/entity conversions
└── exceptions/    Domain exceptions

src/main/resources/static/
├── index.html     Page structure and registration dialogs
├── styles.css     Layout, colors, and responsive design
├── app.js         Form events and API requests
└── buddycab-city.jpg  Local hero image
```

## Configuration and email

Database configuration comes from `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD`. The default URL targets a local `buddycab_db` database and creates it if needed. Set your own credentials in the environment; do not commit real secrets.

Booking email is optional. Set `BUDDYCAB_MAIL_FROM`, `SPRING_MAIL_USERNAME`, and `SPRING_MAIL_PASSWORD` to enable it. Without a sender address configured, the app skips the email attempt.

## Learning notes and current limits

- The trip distance is entered by the client; the application does not calculate routes or use a map service.
- Cab assignment is random among available cabs.
- Booking writes are not yet wrapped in a service transaction, and concurrent requests are not protected with cab locking.
- There is no authentication or authorization. Do not expose the demo database or application publicly as-is.
- `spring.jpa.hibernate.ddl-auto=update` is used for local learning. A production deployment should use database migrations, stronger validation, managed secrets, HTTPS, and operational monitoring.

For a fuller explanation of the code and interview walkthrough, read [BUDDYCAB_GUIDE.md](BUDDYCAB_GUIDE.md). Recent changes are summarized in [PROJECT_UPDATES.md](PROJECT_UPDATES.md).


