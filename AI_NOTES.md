# AI_NOTES.md

## AI Tools Used

* ChatGPT (OpenAI)

---

## How AI Was Used

AI was used as a development assistant throughout the implementation of this project. It helped with understanding Spring Boot best practices, reviewing design decisions, and improving documentation. All generated suggestions were reviewed, modified where necessary, and tested before being included in the project.

---

## AI-Assisted Components

The following areas were assisted by AI:

* Initial project structure and package organization.
* Designing the REST API endpoints.
* Suggestions for the service and repository layers.
* Guidance on exception handling using `@RestControllerAdvice`.
* Recommendations for validation annotations.
* Suggestions for unit and controller test cases.
* Swagger/OpenAPI configuration and endpoint documentation.

---

## Code Reviewed and Modified

The AI-generated suggestions were not copied directly into the project. The following changes were made during implementation:

* Simplified the design by using a `String` for the expense category instead of an enum.
* Chose an embedded H2 database instead of an in-memory collection to demonstrate Spring Data JPA while keeping the project self-contained.
* Updated the service implementation to use constructor injection with `final` dependencies.
* Modified controller methods to match the assignment requirements.
* Improved exception handling and validation messages.
* Adjusted and verified the generated test cases to align with the final implementation.

---

## Validation Performed

Before finalizing the project, the following checks were performed:

* Verified all REST endpoints using Postman.
* Confirmed CRUD operations using the H2 database.
* Executed the Maven test suite successfully.
* Verified request validation and error handling.
* Confirmed Swagger documentation loads correctly.
* Reviewed the code for readability and consistency.

---

## AI Suggestions Not Used

The following suggestions were intentionally not adopted:

* Using DTOs for request and response objects. Since this assignment uses a simple domain model with only a few fields, the entity was used directly to keep the implementation concise.
* Using an enum for expense categories. A plain `String` was chosen to keep the application simple and aligned with the assignment requirements.
* Implementing additional features beyond the assignment scope, such as authentication, pagination, or advanced search, to avoid unnecessary complexity.

---

## Reflection

AI accelerated development by providing implementation ideas, explanations, and code review assistance. However, all design decisions, debugging, testing, and final integration were performed manually to ensure the application met the assignment requirements and behaved correctly.
