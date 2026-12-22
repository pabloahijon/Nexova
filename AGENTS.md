# Project instructions

This repository contains a university software engineering project (Ingeniería del Software II, UCLM) for a housing rental platform called Nexova.

## Technology

- Java 17
- Maven (use the Maven Wrapper: `mvnw` / `mvnw.cmd`)
- Spring Boot 4, Spring MVC and Thymeleaf
- Spring Data JPA with an in-memory H2 database
- Spring Security (roles TENANT and OWNER)
- JUnit 5 and Mockito
- JaCoCo and SonarQube

## Architecture

Prefer a layered architecture:

Controller -> Service -> Repository -> Persistence

Business logic should not be placed directly in controllers.

Packages under `src/main/java/es/uclm/rentalplatform/`: `config`, `domain`, `repository`, `service` and `web`.

## Commands

- Build and run all tests: `./mvnw clean verify` (Windows: `.\mvnw.cmd clean verify`)
- Run the application: `./mvnw spring-boot:run`
- SonarQube analysis: `./mvnw clean verify sonar:sonar -Dsonar.token=<token>`. Never write the token in any file.

## Documentation

- `README.md`: overview, execution and traceability.
- `AI_USAGE.md`: declaration of AI usage.
- `docs/ai/`: AI milestone records (AI-01, AI-02, AI-03).
- `docs/testing/TEST_PLAN.md`: test plan.
- `docs/quality/QUALITY_PLAN.md` and `docs/quality/QUALITY_ISSUES.md`: quality plan and issue register.
- `docs/diagrams/`: domain model, architecture and reservation states.
- `docs/decisions/`: technical decisions and their reasons.

## Development process

Before implementing a task:

1. Read the related issue and its acceptance criteria
2. Inspect the relevant repository files
3. Propose an implementation plan
4. Identify affected components and possible risks.
5. Do not make changes until the plan has been reviewed

 After implementation:

 1. Build the project
 2. Execute the relevant tests
 3. Explain the changes performed
 4. Report any unresolved problem or assumption

## Restrictions

- Do not invent requirements
- Do not silently change architecture
- Do not remove tests to make the build pass
- Do not integrate or approve changes

## Skill: Review persistence implementation

When reviewing a persistence implementation:

1. Review entities, repositories, services and controllers.
2. Verify that business logic is kept outside controllers.
3. Review entity identifiers, JPA relationships and cardinalities.
4. Review the dependencies and H2/JPA configuration.
5. Check that persistence is implemented through the expected architecture:
   Controller -> Service -> Repository -> Persistence.

### Skill: Review change before integration

Use before a pull request is integrated into `main`.

1. Read the related issue and its acceptance criteria.
2. Check that the diff is limited to the scope of the issue.
3. Check that `./mvnw clean verify` has been executed and the build passes.
4. Review the documentation affected by the change (README, TEST_PLAN, QUALITY_PLAN, AI records).
5. Identify new technical debt, known limitations or pending risks.
6. Summarize the findings and wait for human review.

Do not:

- approve pull requests;
- merge or integrate changes;
- hide failing tests, warnings or known limitations.

### Skill: Review JUnit tests

Use this skill when implementing or reviewing automated tests.

1. Read the related issue, acceptance criteria and relevant entries in `TEST_PLAN.md`.
2. Inspect the production code and the affected test classes.
3. Check that each relevant test protects a clear behavior or criterion.
4. Review whether the test uses suitable valid, invalid or boundary data when applicable.
5. Check that assertions verify meaningful outcomes and are not trivially always true.
6. Review whether the test scope is appropriate and avoids unnecessary coupling to implementation details.
7. Check that the test name clearly describes the behavior being verified.
8. Execute the relevant Maven test or verification command.
9. Summarize:
   - what behavior is protected;
   - any weak, fragile or missing test;
   - assumptions or pending questions.

Do not:

- remove or disable tests to make the build pass;
- weaken assertions to obtain a green result;
- change production requirements to fit the test;
- hide failing tests or verification errors;
- add unrelated functionality;
- approve or integrate changes automatically.

Human review is required before integration.

### Skill: Software verification

Use when reviewing tests, Maven, Surefire or JaCoCo.

1. Read the issue and `TEST_PLAN.md`.
2. Inspect existing tests.
3. Interpret test/verify results and reports.
4. Relate coverage to requirements.
5. Propose changes before editing.
6. Wait for human approval.

Never delete tests, weaken asserts or chase coverage only.

### Skill: Software quality analysis

Use when reviewing SonarQube results, quality issues or technical debt.

1. Read QUALITY_PLAN.md.
2. Inspect issue, rule and affected code.
3. Explain why the issue appears.
4. Evaluate its real impact.
5. Relate it to quality objectives and debt.
6. Propose alternative treatments.
7. Identify risks and regression tests.
8. Recommend an action.
9. Wait for human approval.

### Agent limits

- Do not invent requirements or relationships.
- Do not expand the scope of the issue.
- Do not approve or integrate changes.
- The team must execute the final verification and decide whether the implementation is accepted.