<!--
  Project-specific Copilot instructions for the Harmonicare Spring Boot service.
  Keep this concise (20–50 lines). Include concrete commands and file paths so
  an AI coding assistant can be immediately productive editing and testing code.
-->
# Copilot guidance — harmonicare

Brief: This is a small Spring Boot service (groupId=com.harmoni, artifactId=harmonicare).
Key facts are below so an AI agent can make useful, safe edits without asking about
basic build/run/test steps.

## Important files & layout
- Main entry: `src/main/java/com/harmoni/harmonicare/HarmonicareApplication.java` (annotated with `@SpringBootApplication`).
- Code root package: `com.harmoni.harmonicare`. Add controllers/services/repositories under that package (e.g. `...controller`, `...service`, `...repository`).
- Config: `src/main/resources/application.properties` (contains `spring.application.name=harmonicare`).
- Static assets: `src/main/resources/static/` and server templates: `src/main/resources/templates/`.
- Tests: `src/test/java/com/harmoni/harmonicare/` (use SpringBootTest for context tests).

## Build / run / test (explicit)
- This repo uses the Maven wrapper. On Windows use:
  - Build: `mvnw.cmd clean package` (run from repo root `d:/SpringBoot_HC/harmonicare/harmonicare`).
  - Run tests: `mvnw.cmd test`.
  - Start app (dev): `mvnw.cmd spring-boot:run`.
  - Run packaged jar: `java -jar target/harmonicare-0.0.1-SNAPSHOT.jar`.
- To build an OCI image (supported by spring-boot-maven-plugin): use `mvnw.cmd spring-boot:build-image`.

## Runtime environment & dependencies to be aware of
- JDK 17 is required (see `pom.xml` property `java.version`).
- MongoDB is used: `spring-boot-starter-data-mongodb` is declared. Connection details are not in repo; set `spring.data.mongodb.uri` via `application.properties` or environment variables in runtime/CI.
- Lombok is used (annotation processing must be enabled in IDE). The Spring Boot plugin excludes Lombok from the final image/jar (this repo's POM explicitly excludes it).
- Devtools is present for hot-reload during development (runtime scope, optional).

## Testing conventions
- Unit/integration tests use Spring Boot test starters for MongoDB and Web MVC (see `pom.xml`).
- Keep test classes in `src/test/java` mirroring production package names.

## Editing rules & safe patterns (from repository contents)
- When adding new classes, keep them under `com.harmoni.harmonicare` to allow component scanning.
- Do not change the parent Spring Boot version without checking compatibility across starters (current parent: Spring Boot 4.0.4).
- If editing build behavior, preserve the `spring-boot-maven-plugin` configuration (it currently excludes Lombok and manages creating runnable artifacts).

## Debugging / IDE notes
- To enable remote debugging, run with JVM args (example):
  - Windows (cmd): `mvnw.cmd spring-boot:run -Dspring-boot.run.jvmArguments="-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005"`
- Ensure annotation processing is enabled in the IDE so Lombok-generated methods are recognized.

## Quick examples an AI can use
- Add a REST controller file: `src/main/java/com/harmoni/harmonicare/controller/YourController.java` with `@RestController` and `@RequestMapping`.
- Add a Mongo repository: `src/main/java/com/harmoni/harmonicare/repository/YourRepo.java` extending `MongoRepository`.

If anything here is unclear or you want more detail (CI commands, expected env vars, sample Mongo URIs, or existing API endpoints), tell me which area and I will expand or adjust this file.
