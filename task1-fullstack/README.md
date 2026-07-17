# Task 1 — Landing Page + Contact Form (Java Full Stack Internship)

A single Spring Boot project that serves a modern landing page and a REST
endpoint that receives the contact form data and prints it to the console.

## Project structure

```
task1-fullstack/
├── pom.xml
├── src/main/java/com/maincrafts/task1/
│   ├── Task1Application.java     # Spring Boot entry point
│   ├── ContactController.java    # Handles POST /api/contact
│   └── ContactRequest.java       # Form data model (name, email, message)
└── src/main/resources/
    ├── application.properties
    └── static/index.html         # Landing page + contact form (frontend)
```

Because `index.html` lives in `src/main/resources/static`, Spring Boot
serves it automatically — the frontend and backend run from a single
process/port, so there's no CORS setup to worry about.

## How to run it

**Option A — using Maven (recommended)**

```bash
cd task1-fullstack
mvn spring-boot:run
```

**Option B — using an IDE (IntelliJ / VS Code / Eclipse)**

1. Open the `task1-fullstack` folder as a Maven project.
2. Run `Task1Application.java` (the class with `public static void main`).

Then open your browser at:

```
http://localhost:8080
```

## What happens when you submit the form

1. The page's JavaScript sends a `POST` request to `/api/contact` with
   `{ name, email, message }` as JSON.
2. `ContactController` receives it, prints it to the console like:

   ```
   ========== New Contact Form Submission ==========
   Time:    2026-07-17T10:32:14
   Name:    Jane Doe
   Email:   jane@example.com
   Message: Hello there!
   ===================================================
   ```

3. It returns a small JSON confirmation, which the page shows inline
   without reloading.

## Notes

- No database is used yet, per the task spec — data is only printed to
  the console. A natural next step would be adding a JPA entity + repository
  to persist submissions.
- `ContactController` uses `@RequestBody` + a `ContactRequest` DTO instead
  of `@RequestParam`, since the frontend submits JSON via `fetch()` rather
  than a classic HTML form POST. This keeps the UX on one page (no reload)
  while still meeting the "Controller handles form submissions" requirement.
