# UserApi — API test automation

Java API tests for a `/users` endpoint using **TestNG**, **Rest Assured**, and **WireMock** (embedded on a random free port).

## Prerequisites

- JDK 21
- Maven 3.9+

## Run tests

```bash
mvn test
```

WireMock starts automatically in `@BeforeSuite` and loads stubs from `src/test/resources/wiremock/`. You do not need a separate WireMock process on port 8080—stop any manual instance if tests used to run that way.

## IntelliJ IDEA

Right-click the `tests` package or a test class (`UserApiTest`, `UserFilterTest`) and choose **Run**. No manual WireMock step is required.

## Test results database

After a run, SQLite stores per-method results in `test-results.db` (gitignored). Query example:

```sql
SELECT test_name, status, duration_ms FROM test_results ORDER BY execution_time DESC;
```

## Layout

| Package | Role |
|---------|------|
| `tests` | TestNG test classes |
| `client` | Rest Assured HTTP client |
| `dataprovider` | TestNG data providers |
| `utils` | API config, JSON helpers, WireMock lifecycle |
| `listeners` | Persists pass/fail to SQLite |
| `src/test/resources/wiremock` | Stub mappings and response bodies |
