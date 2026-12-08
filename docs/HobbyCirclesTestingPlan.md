**Project Name:** HobbyCircles \
**Version:** 1.0 \
**Date:** 2026-12-08 \
**Purpose:** Requirements test plan for the HobbyCircles application

## Actors

- Group G: Hobby Group/Organization
- Individual I: Individual seeking community based on their hobbies and interests
- Event E: Event hosted by Hobby Group

## Use Cases

#### 1. Group US-7 - Create and modify group profile, US-8 - Create and manage events.

1. Group G1 logs in and creates a profile with description and main interest.
2. G1 updates their profile to change description and profile picture.
3. G1 creates a new event E1 with title, date, and description.
4. G1 logs out.

#### 2. Individual: US‑1 — Register an account, US-2 - Edit an account.

1. Individual I1 logs in for the first time and creates a profile, adding their interests.
2. I1 edits their profile to add new interests or remove old ones.
3. I1 exits.

#### 3. Individual: US‑3 — Browse all groups or by interest, US‑5 — Leave comments/questions under group pages.

1. Individual I1 logs in and navigates to the search page.
2. I1 selects interest or all interests in search criteria.
3. I1 views the list of groups matching the criteria.
4. I1 selects a group G1 to view their profile, event E1, and comment/question Q1.
5. I1 creates a comment/question Q2 on the hobby group page.

#### 4. Individual: US‑4 — RSVP to an event, US‑6 — View calendar of events.

1. Individual I2 logs in for the first time and creates a profile.
2. Individual I2 selects a hobby group from the browse page and RSVPs to event E1 hosted by group G1.
3. Individual I2 views their calendar of events, and E1 is listed on the calendar.
4. Individual I2 selects the event from their calendar to view details of the event, and cancel their RSVP.

#### 5. Group: US-9 - Respond to comments/questions.

1. Group G1 logs in and navigates to the comments/questions section.
2. G1 selects review R1 and responds to it.

#### 6. Group: US-10 - View events calendar and details.

1. Group G1 logs in and navigates to the calendar page.
2. G1 views a calendar that includes all their created events.
3. G1 selects an event to view details, including RSVPd attendees.
4. G1 logs out.

## CROSS-CUTTING TEST SCENARIOS (Non-Functional Requirements)

### Performance Requirements

**Scenario P1: Discover page response time < 2 seconds**

- **Setup:** Server under typical load
- **Steps:**
  1. Measure response time for "Browse" page load with 5 active groups, 10+ events
  2. Repeat 10 times
- **Expected Outcome:** 95% of requests ≤ 2 seconds

**Scenario P2:** Trainer profile details load < 1.5 seconds

- **Setup:** Server under typical load
- **Steps:**
  1. Measure response time for loading a group page (as an individual) with 5 events and 10 comments (5 comments, 5 replies.)
  2. Repeat 10 times
- **Expected Outcome:** 95% of requests ≤ 1.5 seconds

### Security & Privacy Requirements

**Scenario S1:** Role based access control for individual and group data

- **Setup:** Individual tries to access group-only data and vice versa
- **Steps:**
  1. Individual logs in.
  2. Attempts to navigate to "/hobbygroups/dashboard" and access group-only data.
  3. Observe the response
- **Expected Outcome:**
  - Access is denied.
  - Individual is redirected to a login page.
  - No sensitive trainer data is exposed to the individual.

**Scenario S2:** Individual cannot view another individuals calendar.

- **Setup:** Individual I1 logs in, RSVPs to an event
- **Steps:**
  1. Individual I2 logs in.
  2. Tries to navigate to I1s calendar via URL (individuals/1/calendar, individuals/calendar/1)
- **Expected Outcome:**
  - Access is denied.
  - Group is redirected to an error page.
  - No sensitive customer data is exposed to I2.

### Usability Requirements

**Scenario U1:** New customer completes registration and RSVPs to an event in 5 minutes

- **Setup:** New customer participates in hallway testing with a facilitator observing the process.
- **Steps:**
  1. New customer logs in for the first time and creates a profile.
  2. Customer browses groups, selects one of interest and views their events.
  4. Customer RSVPs to a specific event.
  5. Record the time taken from login to booking confirmation.
- **Expected Outcome:**
  - Time to complete registration and book a session is ≤ 5 minutes.