# HobbyCircles backend API

# UML Class Diagram

![Class Diagram](../docs/umldiagram.png)

# API Overview

**Version:** 1.0
**Last Updated:** October 23, 2026

**Base URL:**

- local: http://localhost:8080/api
- production: https://f26-team5.onrender.com/api/

JSON request bodies are validated. The endpoint tables list applicable error
codes: `400 Bad Request` for invalid input, `404 Not Found` for missing
resources, and `409 Conflict` for duplicate records or invalid state
transitions.

MVC use cases and implementations are detailed below the API details. Controllers call the same services as the JSON API, so rules are consistent between the live pages and JSON API.

## Profile and discovery

| Method | Path                            | Purpose                                                    | Response code | Error codes | User story                                                              |
| ------ | ------------------------------- | ---------------------------------------------------------- | ------------- | ----------- | ----------------------------------------------------------------------- |
| `POST` | `/api/hobbygroups`              | Register a group profile   |`201 Created` | `400, 409`  |[US-7](../docs/SRS-HobbyCircles.md#L107)
| `PUT` | `/api/hobbygroups/{hobbyGroupId}`| Update a group profile     |`200 OK` | `400, 404, 409`  |[US-7](../docs/SRS-HobbyCircles.md#L107)
| `GET` | `/api/hobbygroups/{hobbyGroupId}`| View a group profile       |`200 OK` | `404`  |[US-3](../docs/SRS-HobbyCircles.md#L65)
| `GET` | `/api/hobbygroups`               | Browse groups              | `200 OK`| `400`  |[US-3](../docs/SRS-HobbyCircles.md#L65)
| `POST` | `/api/individuals`              | Register an individual profile | `200 Created`| `400, 409`  |[US-1](../docs/SRS-HobbyCircles.md#L44)
| `PUT` | `/api/individuals/{individualId}`| Update a group profile     |`200 OK` | `400, 404, 409`  |[US-2](../docs/SRS-HobbyCircles.md#L55)
| `GET` | `/api/individuals/{individualId}`| View an individual profile       |`200 OK` | `404`  |[US-2](../docs/SRS-HobbyCircles.md#L55)

### Example Hobby Group Request

```http
POST /api/hobbygroups
Content-Type: application/json

 {
    "name": "Greensboro Trail Runners",
    "email": "trailrunners@example.com",
    "password": "RunFast2026",
    "interest": "OUTDOORS"
  }
```
### Example Hobby Group Update Request

```http
PUT /api/hobbygroups/{hobbyGroupId}
Content-Type: application/json

 {
    "name": "Greensboro Trail & Road Runners",
    "email": "runners@example.com",
    "interest": "SPORTS"
  }
```
### Example Individual Request

```http
POST /api/individuals
Content-Type: application/json

 {
    "name": "John Doe",
    "email": "jDoe@example.com",
    "password": "iluvmovies123",
    "interest": "FILM"
  }
```
### Example Individual Update Request

```http
PUT /api/individuals/{individualId}
Content-Type: application/json

 {
    "name": "John Stewart",
    "email": "jStewart@example.com",
    "interest": "FIlM"
  }
```

## Events

| Method | Path                            | Purpose                    | Response code | Error codes | User story                                                              |
| ------ | ------------------------------- | ---------------------------------------------------------- | ------------- | ----------- | ----------------------------------------------------------------------- |
| `POST` | `/api/hobbygroups/{hobbyGroupId}/events`|Create an event     | `201 Created` | `400, 404`  | [US-8](../docs/SRS-HobbyCircles.md#L119)
| `PUT` | `/api/hobbygroups/{hobbyGroupId}/events/{eventId}`|Update an event| `200 OK` | `400, 404`  | [US-8](../docs/SRS-HobbyCircles.md#L119)  
| `GET` | `/api/hobbygroups/{hobbyGroupId}/events` | Browse events          | `200 OK`| `404`  |[US-3](../docs/SRS-HobbyCircles.md#L65)
| `GET` | `/api/hobbygroups/{hobbyGroupId}/events` | View an event          | `200 OK`| `404`  |[US-1.2](../docs/SRS-HobbyCircles.md#L15)     

Event time uses ISO-8601 local date-time values, for example
`"2030-05-10T14:30:00"`.

### Example Event Request

```http
POST /api/hobbygroups/{hobbyGroupId}/events
Content-Type: application/json

{
    "name": "Saturday Morning Group Run",
    "description": "Easy 5-mile run along the greenway. All paces welcome.",
    "interest": "OUTDOORS",
    "location": "Country Park, Greensboro",
    "time": "2026-11-07T08:30:00",
    "status": "PUBLISHED"
  }
```

### Example Event Update Request

```http
PUT /api/hobbygroups/{hobbyGroupId}/events/{eventId}
Content-Type: application/json

{
    "name": "Saturday Morning Group Run (Updated)",
    "description": "Moved to 9 AM. Now a 6-mile route.",
    "interest": "OUTDOORS",
    "location": "Country Park Pavilion 2, Greensboro",
    "time": "2026-11-07T09:00:00",
    "status": "PUBLISHED"
  }
```

## RSVPs and comments

| Method  | Path                                                          | Purpose                                               | Response code | Error codes | User story                                                              |
| ------- | ------------------------------------------------------------- | ----------------------------------------------------- | ------------- | ----------- | ----------------------------------------------------------------------- |
| `GET` | `/api/hobbygroups/{hobbyGroupId}/events/{eventId}/rsvps`| View RSVPs for an event| `200 OK`| `404`  |[US-4](../docs/SRS-HobbyCircles.md#L75)                                  |
| `GET` | `/api/hobbygroups//{hobbyGroupId}/comments`| View comments| `200 OK`| `404`  |[US-2.3](../docs/SRS-HobbyCircles.md#L23) 
| `POST` | `/{hobbyGroupId}/comments/{commentId}/replies`| Reply to comments| `201 Created`| `400, 404`  |[US-9](../docs/SRS-HobbyCircles.md#L128) 
| `GET` | `/api/individuals/{individualId}/rsvps`| View RSVP's created       |`200 OK` | `404`  |[US-6](../docs/SRS-HobbyCircles.md#L95)
| `POST` | `/api/individuals/{individualId}/rsvps` | RSVP to an event | `200 Created`| `400, 409`  |[US-4](../docs/SRS-HobbyCircles.md#L75)
| `GET` | `/api/individuals/{individualId}/comment`| View comments an individual has created   |`200 OK` | `404`  |[US-5](../docs/SRS-HobbyCircles.md#L85)
| `POST` | `/api/individuals/{individualId}/comments` | Create a comment | `200 Created`| `400, 409`  |[US-5](../docs/SRS-HobbyCircles.md#L85)

### Example Comment Reply Request

```http
POST /{hobbyGroupId}/comments/{commentId}/replies
Content-Type: application/json

{
    "replyMessage": "Great question! Yes, beginners are welcome — we have a walk/run group too."
  }
```
### Example RSVP Request

```http
POST /api/individuals/{individualId}/rsvps
Content-Type: application/json

{
    "eventId": 1
}
```
### Example Comment Request

```http
POST /api/individuals/{individualId}/comments
Content-Type: application/json

{
    "hobbyGroupId": 1,
    "message":"Is this group open to beginners?"
}
```
# Use Cases → MVC Implementation

The web interface follows the Model–View–Controller pattern:

| Layer | Where it lives | Role |
| --- | --- | --- |
| **Model** | `entity/`, `dto/`, `service/`, `repository/` | JPA entities hold the data. Services apply the business rules and use repositories to read and write the database. DTO records carry data between controllers and services. |
| **View** | `src/main/resources/templates/` | FreeMarker (`.ftlh`) templates render the HTML. `shared/head.ftlh` and `shared/nav.ftlh` are included on every page. |
| **Controller** | `mvc/` | `AppController` (public pages, login, registration), `IndividualUiController` (`/individuals/...`), and `GroupUiController` (`/hobbygroups/...`) handle requests, call services, and choose a view. |

**Request flow:** a browser request reaches a controller method. The controller checks the login with `UiSession.requireId(session, role)`, calls one or more services, and adds the results to the `Model`. It then returns a template name, or a `redirect:` after a form `POST`. Errors thrown by services (`BadRequestException`, `ConflictException`) are turned into on-page messages by `WebExceptionHandler`. A `NotFoundException` shows `templates/error/404.ftlh`.

The REST controllers in `controller/` (documented above) call the **same services**, so the web pages and the JSON API share the same rules.

---

## Customer (Individual) Use Cases

### [US-1 – Register an account](../docs/SRS-HobbyCircles.md#L44)
| Route | Controller method | Service call(s) | View |
| --- | --- | --- | --- |
| `GET /register` | `AppController.register` | — | `public/register` |
| `GET /register/individual` | `AppController.registerIndividual` | — | `public/individual-register` |
| `POST /register/individual` | `AppController.createIndividual` | `individualService.register` | redirect → `/individuals/dashboard` |

**Model:** `Individual`, `Interest`, `IndividualRegistrationRequest`, `IndividualResponse`

### [US-2 – Edit an account](../docs/SRS-HobbyCircles.md#L55)
| Route | Controller method | Service call(s) | View |
| --- | --- | --- | --- |
| `GET /individuals/edit` | `IndividualUiController.editDetails` | `individualService.getProfile` | `individuals/edit` |
| `POST /individuals/edit` | `IndividualUiController.updateDetails` | `individualService.updateProfile` | redirect → `/individuals/dashboard` |

**Model:** `Individual`, `IndividualUpdateRequest`, `IndividualResponse`

### [US-3 – Browse all groups or by interest](../docs/SRS-HobbyCircles.md#L65)
| Route | Controller method | Service call(s) | View |
| --- | --- | --- | --- |
| `GET /individuals/browse?interest=` | `IndividualUiController.browse` | `hobbyGroupService.browse(interest)` | `individuals/browse` |
| `GET /individuals/groups/{groupId}` | `IndividualUiController.groupProfile` | `hobbyGroupService.getProfile`, `eventService.browse`, `commentService.listForHobbyGroup` | `individuals/group-profile` |
| `GET /group/{id}/picture` | `AppController` (picture endpoint) | `hobbyGroupService.writeProfilePicture` | image stream |

**Model:** `HobbyGroup`, `Interest`, `HobbyGroupResponse`, `EventResponse`

### [US-4 – RSVP to events](../docs/SRS-HobbyCircles.md#L75)
| Route | Controller method | Service call(s) | View |
| --- | --- | --- | --- |
| `GET /individuals/event/{eventId}` | `IndividualUiController.viewEvent` | `eventService.getEvent`, `rsvpService.isRsvpd` | `individuals/event` |
| `POST /individuals/event/{eventId}/rsvp` | `IndividualUiController.rsvp` | `rsvpService.create` | redirect → event page |
| `POST /individuals/event/{eventId}/cancel-rsvp` | `IndividualUiController.cancelRsvp` | `rsvpService.cancelRsvp` | redirect → event page |

**Model:** `RSVP`, `Event`, `RsvpEventRequest`, `RsvpResponse`, `EventResponse`

### [US-5 – Leave comments under group pages](../docs/SRS-HobbyCircles.md#L85)
| Route | Controller method | Service call(s) | View |
| --- | --- | --- | --- |
| `POST /individuals/groups/{groupId}/comment` | `IndividualUiController.comment` | `commentService.create` | redirect → `/individuals/groups/{groupId}` |
| `GET /individuals/groups/{groupId}` | `IndividualUiController.groupProfile` | `commentService.listForHobbyGroup` | `individuals/group-profile` (shows the comments) |

**Model:** `Comment`, `CommentRequest`, `CommentResponse`

### [US-6 – View calendar of events](../docs/SRS-HobbyCircles.md#L95)
| Route | Controller method | Service call(s) | View |
| --- | --- | --- | --- |
| `GET /individuals/calendar?month=yyyy-MM` | `IndividualUiController.calendar` | `rsvpService.listForIndividual` | `individuals/calendar` |
| `GET /individuals/dashboard` | `IndividualUiController.dashboard` | `individualService.getProfile`, `rsvpService.listForIndividual`, `commentService.listForIndividual` | `individuals/dashboard` |

**Model:** `RSVP`, `Event`, `RsvpResponse`. The controller builds the month grid as `CalendarDay` / `CalendarEvent` view records. Only the logged-in individual's RSVPs are loaded, so the calendar is private.

---

## Provider (Group) Use Cases

### [US-7 – Create and modify group profile](../docs/SRS-HobbyCircles.md#L107)
| Route | Controller method | Service call(s) | View |
| --- | --- | --- | --- |
| `GET /register/group` | `AppController.showGroupRegistrationForm` | — | `public/group-register` |
| `POST /register/group` | `AppController.registerGroup` | `hobbyGroupService.register`, `hobbyGroupService.updateProfilePicture` | redirect → `/hobbygroups/dashboard` (form re-shown with errors on failure) |
| `GET /hobbygroups/edit` | `GroupUiController.showAccountForm` | `hobbyGroupService.getProfile` | `group/edit` |
| `POST /hobbygroups/edit` | `GroupUiController.updateAccount` | `hobbyGroupService.updateProfile` | redirect → `/hobbygroups/dashboard` (form re-shown with errors on failure) |
| `GET /hobbygroups/dashboard` | `GroupUiController.dashboard` | `hobbyGroupService.getProfile`, `eventService.browse`, `commentService.listForHobbyGroup` | `group/dashboard` |

**Model:** `HobbyGroup`, `Interest`, `HobbyGroupRegistrationRequest`, `HobbyGroupUpdateRequest`, `HobbyGroupResponse`

### [US-8 – Create and manage services (events)](../docs/SRS-HobbyCircles.md#L118)
| Route | Controller method | Service call(s) | View |
| --- | --- | --- | --- |
| `GET /hobbygroups/event-form` | `GroupUiController.showEventForm` | — | `group/event-form` |
| `POST /hobbygroups/events` | `GroupUiController.createEvent` | `hobbyGroupService.getProfile`, `eventService.create` | redirect → `/hobbygroups/dashboard` |
| `GET /hobbygroups/events/{eventId}/edit` | `GroupUiController.showEditForm` | `eventService.getEvent` | `group/event-form` (prefilled) |
| `POST /hobbygroups/events/{eventId}/edit` | `GroupUiController.updateEvent` | `eventService.updateEvent` | redirect → `/hobbygroups/events/{eventId}` |
| `POST /hobbygroups/events/{eventId}/cancel` | `GroupUiController.cancelEvent` | `eventService.delete` | redirect → `/hobbygroups/dashboard` with confirmation pop-up |

**Model:** `Event`, `EventRequest`, `EventUpdateRequest`, `EventResponse`

### [US-9 – Reply to comments](../docs/SRS-HobbyCircles.md#L129)
| Route | Controller method | Service call(s) | View |
| --- | --- | --- | --- |
| `GET /hobbygroups/dashboard` | `GroupUiController.dashboard` | `commentService.listForHobbyGroup` | `group/dashboard` (Questions and Comments section) |
| `POST /hobbygroups/comments/{commentId}/reply` | `GroupUiController.replyToComment` | `commentService.reply` | redirect → `/hobbygroups/dashboard` |

**Model:** `Comment`, `CommentReplyRequest`, `CommentResponse`

### [US-10 – View events calendar and details](../docs/SRS-HobbyCircles.md#L139)
| Route | Controller method | Service call(s) | View |
| --- | --- | --- | --- |
| `GET /hobbygroups/calendar?month=yyyy-MM` | `GroupUiController.calendar` | `eventService.browse` | `group/calendar` |
| `GET /hobbygroups/events/{eventId}` | `GroupUiController.viewEvent` | `eventService.getEvent`, `rsvpService.getRsvps` | `group/event` |

**Model:** `Event`, `RSVP`, `EventResponse`, `RsvpResponse`. The calendar is built from `CalendarDay` / `CalendarEvent` view records, and each event links to its details page.

---

## Supporting Flows (all users)

| Route | Controller method | Service call(s) | View |
| --- | --- | --- | --- |
| `GET /` | `AppController.home` | `hobbyGroupService.browse` | `public/index` |
| `GET /login` | `AppController.login` | — | `public/login` |
| `POST /login` | `AppController.authenticate` | `hobbyGroupService.authenticate` / `individualService.authenticate` | redirect → role dashboard (stores `userId`, `userRole`, `userName` in the session) |
| `POST /logout` | `AppController.logout` | — (invalidates session) | redirect → `/` |
| any unknown URL / `NotFoundException` | Spring Boot error handling | — | `error/404` |
