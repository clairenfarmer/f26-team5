## Title
> Hobby Circles

## Team Members
> Claire Farmer

> Jay Solomon

## Description
Hobby Circles is an event promotion platform designed to connect individuals to hobby groups of similar interests. The system supports customers seeking one-time events, or  regularly scheduled club meetings. Hobby Circles streamlines the process of discovering groups and events, RSVPing, tracking past events, and leaving questions and comments all within a clean, user-centered interface. 

## App Functions
1. Customer
    1. **Create/modify customer profile** - Register as an individial and choose interests
    2. **View available services** - Browse organizations by interest
    3. **RSVP to available events** - RSVP to events created by organizations 
    4. **Write comments under group profiles** - Leave questions and feedback on organization profiles
    5. **View RSVPs calendar and details** - View past and upcoming RSVPS in a calendar, and details for each RSVP

2. Provider (Group):
     1. **Create and modify group profile** - Register as an group, add and edit account details including description and interest category. View acount details in a dashboard.
     2. **Create and manage services** - Publish event posts, edit details, and cancel events.
     3. **Reply to comments** - View and answer customer questions and respond to feedback.
     4. **View events calendar and details** - View past and upcoming events in a calendar, and details for each event.

## Project Structure

The repository is split into three areas: the running application (`backend-api/`), the original design prototype (`high-fidelity-prototype/`), and project documentation (`docs/`).

```
f26-team5/
├── backend-api/                 # Spring Boot application (REST API + server-rendered web pages)
├── docs/                        # SRS, UML class diagram, prototype presentation
├── high-fidelity-prototype/     # Static HTML/CSS mockups used for the prototype milestone
├── .github/                     # GitHub configuration
└── README.md
```

### `backend-api/` – the application

A Maven project (Spring Boot, Spring Data JPA, PostgreSQL, FreeMarker). Run it with `./mvnw spring-boot:run`, or build the image with the included `Dockerfile`. The API endpoint documentation lives in [`backend-api/README.md`](backend-api/README.md).

The Java code in `src/main/java/com/csc340/hobbycircles/` is organized in layers:

| Package | Responsibility |
| --- | --- |
| `entity/` | JPA entities that map to database tables: `HobbyGroup`, `Individual`, `Event`, `RSVP`, `Comment`, and the `Interest` enum. |
| `repository/` | Spring Data repositories that query the database for each entity. |
| `dto/` | Request and response records (e.g. `EventRequest`, `HobbyGroupResponse`). They control what data comes in from forms or API calls and what goes back out, so entities are never exposed directly. |
| `service/` | Business logic and validation (registration, authentication, event and RSVP rules, comment replies), plus the custom exceptions (`BadRequestException`, `NotFoundException`, `ConflictException`) used to report errors. |
| `controller/` | REST controllers under `/api/...` that return JSON (`HobbyGroupController`, `IndividualController`). |
| `mvc/` | Web (UI) controllers that return FreeMarker pages: `AppController` for public pages, login and registration, `GroupUiController` for `/hobbygroups/...` pages, and `IndividualUiController` for `/individuals/...` pages. Also holds `UiSession` (login and role check) and `WebExceptionHandler` (turns service errors into messages shown on the page). |
| `config/` | Application configuration, such as the password encoder bean. |

Both the REST controllers and the UI controllers call the **same service layer**, so the JSON API and the web pages share the same rules.

Non-Java resources are in `src/main/resources/`:

| Folder | Contents |
| --- | --- |
| `templates/public/` | Pages anyone can see: home, login, the register chooser, individual and group registration. |
| `templates/individuals/` | Pages for logged-in individuals: dashboard, browse groups, group profile, event details, calendar, edit account. |
| `templates/group/` | Pages for logged-in hobby groups: dashboard, calendar, create/edit event form, event details, edit account. |
| `templates/shared/` | Fragments included on every page: `head.ftlh` (Bootstrap and stylesheet links) and `nav.ftlh` (role-based navigation bar with logout). |
| `templates/error/` | Contains a custome 404 error pages (`404.ftlh`), picked up automatically by Spring Boot. |
| `static/styles/` | `styles.css`, the shared stylesheet. |
| `static/images/` | Images used on group and event pages. |
| `application.properties` | Database, server port and FreeMarker settings. |

### `docs/` – documentation

- `SRS-HobbyCircles.md`: software requirements specification and user stories.
- `umldiagram.png`: UML class diagram of the entities.
- `Prototype Presentation.pdf`: slides from the prototype milestone.

### `high-fidelity-prototype/` – design mockups

Static HTML pages built before the backend existed. They're kept for reference only; the live pages are the FreeMarker templates in `backend-api`.

- `index.html`, `login.html`, `styles.css`: shared landing and login mockups.
- `customer-prototype-pages/`: individual (customer) views such as the dashboard, browse groups, group page, and calendar.
- `provider-prototype/`: hobby group (provider) views such as the dashboard, event form, and calendar.


