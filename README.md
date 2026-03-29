# Places Map API

A Spring Boot service that stores favourite places in MSSQL and fetches Google Place details via a nested API call.

## Tech Stack
- Java 21, Spring Boot 3
- Web, WebFlux (WebClient), Data JPA, Validation
- MSSQL (TESTDB)
- Gradle

## Prerequisites
- JDK 21
- MSSQL running locally with database `TESTDB`
- Google Maps API key (Place Details). Put it in `application.properties` or supply as an environment variable.

## Configuration
Edit `src/main/resources/application.properties`:
- `spring.datasource.url`, `spring.datasource.username`, `spring.datasource.password`
- `google.maps.api-key`
- `google.maps.place-details-url` (standard Place Details endpoint by default)
- `webclient.connect-timeout-ms` / `webclient.read-timeout-ms` (timeouts for Google calls)
- Logging path: `logs/application.log`

## Build & Run
```bash
./gradlew clean bootRun
# or
./gradlew bootJar && java -jar build/libs/places-api-0.0.1-SNAPSHOT.jar
```

## APIs
- `POST /api/favourites`  
  Body: `FavouritePlaceRequest` (placeId, name, address, lat, lng). Creates or returns an existing favourite.
- `GET /api/favourites?page=0&size=10`  
  Paged list (10 per page) ordered by newest first.
- `GET /api/places/details/{placeId}`  
  Calls the Google Place Details API and returns the upstream response.
- Errors are handled by `GlobalExceptionHandler`.

## Logging
- Controllers log key request/response points.
- Application logs are written to `logs/application.log` (ensure the directory is writable).

## Postman Collection
- Import `src/main/java/com/wkz/places_api/postman/Postman Collection.json` for ready-made requests. Adjust base URL and API key variables as needed.

## Notes
- Transactions are applied in `FavouriteServiceImpl`.
- WebClient is configured with connection/read timeouts and upstream error mapping (502/504).

## Database Schema
- MSSQL DDL script: `src/main/java/com/wkz/places_api/mssql/createTable.sql`
- Database name: `TESTDB`

## Startup Order
1) Start MSSQL and run the DDL (`createTable.sql`) on `TESTDB`.
2) Start backend  
   ```bash
   ./gradlew bootRun
   ```
3) Start frontend (React project)  
   ```bash
   npm start
   ```
4) Test flow  
   - Search a place (e.g., "KLCC"), pick from dropdown, map jumps to the location.  
   - The place appears in history.  
   - Click "☆" to trigger frontend -> backend API -> MSSQL.

## FAQ
- Google Maps not showing?  
  Check `.env` API key and ensure "Maps JavaScript API" and "Places API" are enabled.
- MSSQL connection fails?  
  Verify `application.properties` credentials/port; default MSSQL port is 1433.
- CORS error?  
  Ensure `WebConfig.java` `allowedOrigins` includes your frontend origin (e.g., `http://localhost:3000`).
