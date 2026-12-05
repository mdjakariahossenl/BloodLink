# BloodLink

BloodLink is a monorepo with a native Android application and a Spring Boot REST API. Render hosts the API and its PostgreSQL database; the Android application is built and distributed separately.

## Project layout

- `Andriod/` - Android application (Java, Gradle, min SDK 26).
- `Bloodlink/bloodlink-backend/` - Spring Boot backend (Java 21, Maven, JDBC).
- `render.yaml` - Render Blueprint for the backend and PostgreSQL database.

The backend uses PostgreSQL. The Android app's SQLite database is local device storage and remains unchanged. The backend creates its PostgreSQL tables at startup. Existing local SQLite data is not automatically migrated.

## Deploy to Render

### Blueprint deployment

1. In Render, choose **New → Blueprint**.
2. Connect `mdjakariahossenl/jack` on branch `main`.
3. Review the services and database from `render.yaml`, then apply the Blueprint.
4. Wait for the database and service to become available. Render supplies `DATABASE_URL` from the PostgreSQL service; the backend accepts Render's `postgres://`/`postgresql://` URL and extracts its credentials at runtime.
5. Test `https://<service-name>.onrender.com/api/status`. It should return the API status JSON.

The Blueprint sets `rootDir` to `Bloodlink/bloodlink-backend`, where the Dockerfile is located. To configure an existing Render service manually, use:

- **Root Directory:** `Bloodlink/bloodlink-backend`
- **Dockerfile Path:** `Dockerfile`
- **Docker Context:** `.`
- **Health Check Path:** `/api/status`

The Dockerfile path is relative to the configured root directory. Leaving it as the repository-root default (`Dockerfile`) causes the reported “Dockerfile: no such file” error.

For manual database configuration, provide `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` using the connection details from the Render Postgres instance. Never commit those values.

### Android app connection

The Android client uses Retrofit. It defaults to `http://10.0.2.2:8080/` for the Android emulator in debug builds. Build against the deployed HTTPS endpoint with:

```powershell
cd Andriod
.\gradlew.bat :app:assembleDebug -PbloodlinkApiBaseUrl=https://<service-name>.onrender.com/
```

For a release build, use the same property with the Render HTTPS URL:

```powershell
.\gradlew.bat :app:assembleRelease -PbloodlinkApiBaseUrl=https://<service-name>.onrender.com/
```

Cleartext HTTP is enabled only in the Android debug manifest for local emulator development; release builds disallow it. Native Android clients are not subject to browser CORS enforcement. Existing wildcard CORS annotations do not provide authentication.

## Local development and builds

The backend connects to `jdbc:postgresql://localhost:5432/bloodlink` by default, using user `postgres` and an empty password. Set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` for a local PostgreSQL instance, then run from `Bloodlink/bloodlink-backend/`:

```powershell
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

To enable the demo-only `/api/search-demo` route locally, set `SPRING_PROFILES_ACTIVE=local`. It is not registered in the default Render profile.

Build the Android debug app from `Andriod/` with `.\gradlew.bat :app:assembleDebug`. Android SDK 35 is required.

## Free-plan limitations and security

Render's free web service spins down after 15 minutes without traffic and can take about a minute to start again. Free Postgres is limited to 1 GB and expires 30 days after creation. Use paid plans for persistent production data.

The current backend stores passwords as plaintext and its password-reset endpoint does not verify email ownership. HTTPS protects passwords in transit but does not make these flows safe for real users. Add password hashing and a verified reset flow before production use. Local `.env` files, database files, and signing keys are excluded from Git.
