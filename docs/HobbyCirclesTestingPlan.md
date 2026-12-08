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
  1. Measure response time for "Browse" page load with 5 active providers, 10+ services
  2. Repeat 10 times
- **Expected Outcome:** 95% of requests ≤ 2 seconds

**Scenario P2:** Trainer profile details load < 1.5 seconds

- **Setup:** Server under typical load
- **Steps:**
  1. Measure response time for loading a trainer profile with 5 services and 10 reviews
  2. Repeat 10 times
- **Expected Outcome:** 95% of requests ≤ 1.5 seconds

### Security & Privacy Requirements

**Scenario S1:** Role based access control for trainer and customer data

- **Setup:** Customer tries to access trainer-only data and vice versa
- **Steps:**
  1. Customer logs in.
  2. Attempts to navigate to "/trainer/dashboard" and access trainer-only data.
  3. Observe the response.
- **Expected Outcome:**
  - Access is denied.
  - Customer is redirected to an error page or login page.
  - No sensitive trainer data is exposed to the customer.

**Scenario S2:** Farmer cannot edit customer's review

- **Setup:** Trainer logs in, customer has written a critical review for a session.
- **Steps:**
  1. Trainer logs in.
  2. Views the customer's review.
  3. Attempts to edit or delete the customer's review (via URL or API).
- **Expected Outcome:**
  - Access is denied.
  - Trainer is redirected to an error page or login page.
  - No sensitive customer data is exposed to the trainer.

### Usability Requirements

**Scenario U1:** New customer completes registration and books a session within 5 minutes

- **Setup:** New customer participates in hallway testing with a facilitator observing the process.
- **Steps:**
  1. New customer logs in for the first time and creates a profile.
  2. Customer edits their profile to add preferences.
  3. Customer browses available services and selects one.
  4. Customer books a session with a provider.
  5. Record the time taken from login to booking confirmation.
- **Expected Outcome:**
  - Time to complete registration and book a session is ≤ 5 minutes.