# Terminal Accessibility Retest

Track whether fixes remove access barriers on payment and self-service terminals.

## Live demo

[Watch the recorded walkthrough](docs/demo.webm). Use the installation instructions to try the app locally.

## Screenshots

![Retests](docs/screenshot.png)
![Record editor](docs/editor.png)

## Main features

- Search records by title, owner, reference or notes. Filter by barrier type and sort by title or due date.
- Create and edit records with a deadline and a checked value for test steps repeated.
- Review the evidence for closed records on the verified results page.

## Technology used

Angular, TypeScript, Java 21, Spring Boot, JDBC and H2.

## Installation instructions

Use Node.js 24, Java 21 and Maven. From `backend/`, run `mvn spring-boot:run`. From the project root, run `npm ci` then `npm run dev`. Open the address printed by the frontend.

## Commercial licensing/contact

Contact [Amitesh2022](https://github.com/Amitesh2022) for commercial licensing.

## Business problem and users

Terminal test coordinators need to repeat customer journeys and document whether a release fixes the reported barrier. [Official background](https://commission.europa.eu/strategy-and-policy/policies/justice-and-fundamental-rights/disability/european-accessibility-act-eaa_en).

## Key workflows

Open the queue, find a record or create one, and save the evidence as it moves through the review. Mark the case verified only after documenting the repeated steps and observed result. This is not a certification tool.

## Framework highlights

Angular uses a standalone OnPush component, signals for state and computed views.

## Java backend highlights

Spring Boot separates the HTTP API, service and JDBC repository. It provides list, search, create and update endpoints, validation errors and a health endpoint. A local H2 database stores records.

## Architecture and state flow

The frontend reads `/api/records` through its development proxy. The API validates each write and returns the saved record. Queue, editor, guide and evidence pages use hash routes.

## Accessibility and responsive behaviour

Fields have labels, visible keyboard focus and text stage labels. Live messages report results and errors, and layouts stack on narrow screens.

## Verification commands

- `npm test` and `npm run build`.
- `cd backend && mvn verify`.

## Structure

- `src/`: interface, state and tests.
- `backend/`: Java API, validation, persistence and integration tests.
- `docs/`: screenshots and walkthrough.

## Tradeoffs

The sample records are fictional. This local demo has no sign-in, production integrations or audit history. Mark the case verified only after documenting the repeated steps and observed result. This is not a certification tool.

## Roadmap

Add device firmware history and reusable test steps.
