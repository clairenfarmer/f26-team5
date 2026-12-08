**Project Name:** FitMatch \
**Version:** 1.0 \
**Date:** 2026-11-15 \
**Purpose:** Requirements test plan for the FitMatch application

## Actors

- Provider P: Trainer, Coach, or Fitness Professional
- Customer C: User seeking fitness services
- Service S: Training Service offered by a Provider

## Use Cases

#### 1. Provider US-5 - Create and update trainer profile, US-6 - Define services and pricing.

1. Provider P1 logs in and creates a profile with credentials.
2. P1 updates their profile to add specialties and availability.
3. P1 creates a new service S1 with searchable criteria (title, category, description).
4. P1 logs out.

#### 2. Customer: US‑1 — Register & manage profile

1. Customer C1 logs in for the first time and creates a profile.
2. C1 edits their profile to add preferences.
3. C1 exits.

#### 3. Customer: US‑3 — Book a training session, US‑4 — Write a review after a session

1. Customer C2 logs in for the first time and creates a profile.
2. C2 edits their profile to add preferences.
3. Customer C2 selects a recommended provider and books a session for service S1 with provider P1 at a specific time.
4. Customer C2 completes a training session with the provider.
5. C2 writes a review R1 for the session and submits it.
6. The review R1 is saved and visible to other customers.

#### 4. Customer: US‑2 — Browse trainers by goal category

1. Customer C1 logs in and navigates to the search page.
2. C1 enters search criteria (e.g., training type).
3. C1 views the list of providers matching the criteria.
4. C1 selects a provider P1 to view their profile, service S1, and review R1.
5. C1 books a session with provider P1 for service S1 at a specific time.

#### 5. Provider: US-7 - Respond to reviews

1. Provider P1 logs in and navigates to the reviews section.
2. P1 selects review R1 and responds to it.

#### 6. Provider: US-8 - View customer statistics

1. Provider P1 logs in and navigates to the statistics dashboard.
2. P1 views aggregated data on customer engagement, session attendance, and feedback.
3. P1 uses the insights to adjust their services and offerings.
4. P1 logs out.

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