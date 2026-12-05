<<<<<<< HEAD
# BloodLink

BloodLink is a blood donor and recipient application with an Android client and a Spring Boot REST API backed by PostgreSQL.

## Project layout

- `Andriod/` - Android application (Java, Gradle, min SDK 26).
- `Bloodlink/bloodlink-backend/` - Spring Boot backend (Java 21, Maven, PostgreSQL).

## Build

Build the Android debug app from `Andriod/`:

```powershell
.\gradlew.bat :app:assembleDebug
```

Run backend tests from `Bloodlink/bloodlink-backend/`:

```powershell
.\mvnw.cmd test
```

The Android build requires Android SDK 35.

## Run the backend locally

The backend expects PostgreSQL. Set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` in the environment, then run `.\mvnw.cmd spring-boot:run` from `Bloodlink/bloodlink-backend/`. Without environment variables it connects to `jdbc:postgresql://localhost:5432/bloodlink` as `postgres` with an empty password.

The backend creates its tables at startup. Existing SQLite data is not automatically migrated; the hosted PostgreSQL database starts empty.

## Deploy the backend to Render

Create a Blueprint from this repository and Render will use [`render.yaml`](./render.yaml) to create the API service and PostgreSQL database. The Blueprint uses Render's free plans for a no-cost prototype: free web services can spin down when idle, and free PostgreSQL databases expire after 30 days. Choose paid plans in Render for persistent production use.

Render hosts the backend API, not the Android app. After deploying, build the Android app with the URL shown for the Render service:

```powershell
.\gradlew.bat :app:assembleDebug -PbloodlinkApiBaseUrl=https://YOUR-SERVICE.onrender.com/
```

For Android emulator development, the default API URL is `http://10.0.2.2:8080/`.
=======
# BloodLink
>>>>>>> d3e8749b2fbba010a72965d3e59fcea9630f6c1b
