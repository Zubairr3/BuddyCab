# BuddyCab project notes

## What the project does
BuddyCab is a Spring Boot and MySQL cab booking REST application with a small browser interface served from Spring Boot. A customer supplies pickup, destination and trip distance. The server picks a random available cab, finds its driver, calculates distance multiplied by the cab rate, saves a booking, marks the cab unavailable and returns the booking details.

The browser is at `http://localhost:8080/`. Swagger UI is at `/swagger-ui/index.html`. The project uses Java 21, Maven, Spring Web MVC, Spring Data JPA, Hibernate and MySQL.

## New work in this version
- `src/main/resources/static/index.html`, `styles.css` and `app.js` provide a responsive two-step screen: create a customer, then book a ride. JavaScript calls the existing JSON endpoints and displays server errors or the fare/status.
- `CustomerResponse` now includes `customerId`. `CustomerTransformer` fills it from the saved customer. This lets the page pass the actual generated ID into the booking URL.
- `application.properties` reads database and mail settings from environment variables. No database or SMTP passwords are stored in the project.
- Booking confirmation email is optional. Set `BUDDYCAB_MAIL_FROM` and SMTP environment variables to enable it. If no sender is set, booking does not attempt to send email.

## Run it locally
1. Install JDK 21 and Maven (or use `mvnw.cmd`). Start MySQL and provide `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD`. Defaults target a local `buddycab_db` database and `root` with an empty password; change them to match your setup.
2. From the project folder run `mvnw.cmd spring-boot:run` (Windows) or `./mvnw spring-boot:run` (macOS/Linux).
3. Open `http://localhost:8080/`, create a customer, then book a ride using the ID shown after creation. An available cab with a driver must already exist.
4. Email is disabled unless `BUDDYCAB_MAIL_FROM`, `SPRING_MAIL_USERNAME`, and `SPRING_MAIL_PASSWORD` are configured (plus host/port if needed).

## Existing API flow
- `POST /customer/add` creates a customer and returns its generated ID.
- `POST /driver/add` creates a driver.
- `POST /cab/add/cab/driver/{driverId}` assigns a cab to the driver.
- `POST /booking/add/customer/{customerId}` books a ride.
- Customer and driver GET endpoints documented in `BUDDYCAB_GUIDE.md` remain available.

## How to explain the code
Controllers receive HTTP requests and call services. Services apply the booking rules and use repositories to read/write entities. Entities describe database tables and relationships. Request DTOs define incoming JSON; response DTOs define outgoing JSON. Transformers map between DTOs and entities. The static frontend uses `fetch()` to send JSON to these controllers.

## Known limits before a real public launch
This is a learning project, not a production-ready dispatch platform. It trusts the supplied distance, chooses a random cab, and has no map/routing integration. Booking writes are not wrapped in a transaction and simultaneous requests may contend for the same cab. Add request validation, centralized error responses, transactional booking/locking, authentication, HTTPS, database migrations, logging/monitoring, backups and deployment configuration before exposing it publicly. Hibernate `ddl-auto=update` is convenient locally but should be replaced with managed migrations for production.
