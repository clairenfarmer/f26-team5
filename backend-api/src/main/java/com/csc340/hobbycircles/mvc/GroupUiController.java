package com.csc340.hobbycircles.mvc;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.csc340.hobbycircles.dto.CommentReplyRequest;
import com.csc340.hobbycircles.dto.EventRequest;
import com.csc340.hobbycircles.dto.EventResponse;
import com.csc340.hobbycircles.dto.EventUpdateRequest;
import com.csc340.hobbycircles.dto.HobbyGroupResponse;
import com.csc340.hobbycircles.dto.HobbyGroupUpdateRequest;
import com.csc340.hobbycircles.entity.Interest;
import com.csc340.hobbycircles.service.BadRequestException;
import com.csc340.hobbycircles.service.CommentService;
import com.csc340.hobbycircles.service.ConflictException;
import com.csc340.hobbycircles.service.EventService;
import com.csc340.hobbycircles.service.HobbyGroupService;
import com.csc340.hobbycircles.service.RsvpService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/hobbygroups")
public class GroupUiController {
    private final HobbyGroupService hobbyGroupService;
    private final EventService eventService;
    private final CommentService commentService;
    private final RsvpService rsvpService;

    public GroupUiController(HobbyGroupService hobbyGroupService, EventService eventService,
            CommentService commentService, RsvpService rsvpService) {
        this.hobbyGroupService = hobbyGroupService;
        this.eventService = eventService;
        this.commentService = commentService;
        this.rsvpService = rsvpService;
    }

    // view a single event: stats, details, and who has RSVP'd
    @GetMapping("/events/{eventId}")
    public String viewEvent(@PathVariable Long eventId, HttpSession session, Model model) {
        Long groupId = UiSession.requireId(session, "group");
        EventResponse event = eventService.getEvent(eventId);
        if (!event.hobbygroupId().equals(groupId)) {
            throw new BadRequestException("Event does not belong to this hobby group.");
        }
        long daysUntil = ChronoUnit.DAYS.between(LocalDate.now(), LocalDateTime.parse(event.time()).toLocalDate());
        model.addAttribute("event", event);
        model.addAttribute("daysUntil", daysUntil);
        model.addAttribute("rsvps", rsvpService.getRsvps(groupId, eventId));
        return "group/event";
    }

    // edit an event: show the form prefilled with the current values
    @GetMapping("/events/{eventId}/edit")
    public String showEditForm(@PathVariable Long eventId, HttpSession session, Model model) {
        Long groupId = UiSession.requireId(session, "group");
        EventResponse event = findOwnedEvent(groupId, eventId);
        model.addAttribute("name", event.name());
        model.addAttribute("time", event.time().length() > 16 ? event.time().substring(0, 16) : event.time());
        model.addAttribute("location", event.location());
        model.addAttribute("description", event.description());
        addEditFormAttributes(model, eventId);
        return "group/event-form";
    }

    // edit an event: handle the submitted form
    @PostMapping("/events/{eventId}/edit")
    public String updateEvent(
            @PathVariable Long eventId,
            @RequestParam String name,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime time,
            @RequestParam String location,
            @RequestParam(required = false) String description,
            HttpSession session,
            Model model) {
        Long groupId = UiSession.requireId(session, "group");
        EventResponse existing = findOwnedEvent(groupId, eventId);

        String cleanName = name.trim();
        String cleanLocation = location.trim();
        String cleanDescription = description == null ? null : description.trim();

        String error = validateEventFields(cleanName, cleanLocation, cleanDescription);
        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("name", cleanName);
            model.addAttribute("time", time.toString());
            model.addAttribute("location", cleanLocation);
            model.addAttribute("description", cleanDescription);
            addEditFormAttributes(model, eventId);
            return "group/event-form";
        }

        // the form has no interest or status fields, so keep the event's existing values
        eventService.updateEvent(groupId, eventId, new EventUpdateRequest(
                cleanName, cleanDescription, existing.Interest(), cleanLocation, time, existing.status()));
        return "redirect:/hobbygroups/events/" + eventId;
    }

    private EventResponse findOwnedEvent(Long groupId, Long eventId) {
        EventResponse event = eventService.getEvent(eventId);
        if (!event.hobbygroupId().equals(groupId)) {
            throw new BadRequestException("Event does not belong to this hobby group.");
        }
        return event;
    }

    private void addEditFormAttributes(Model model, Long eventId) {
        model.addAttribute("heading", "Edit Event");
        model.addAttribute("formAction", "/hobbygroups/events/" + eventId + "/edit");
    }

    private String validateEventFields(String name, String location, String description) {
        if (name.isEmpty() || name.length() > 150) {
            return "Event name is required and must be 150 characters or fewer.";
        }
        if (location.isEmpty() || location.length() > 255) {
            return "Location is required and must be 255 characters or fewer.";
        }
        if (description != null && description.length() > 2000) {
            return "Description must be 2000 characters or fewer.";
        }
        return null;
    }

    // reply to a comment from the dashboard
    @PostMapping("/comments/{commentId}/reply")
    public String replyToComment(
            @PathVariable Long commentId,
            @RequestParam String replyMessage,
            HttpSession session) {
        Long groupId = UiSession.requireId(session, "group");
        commentService.reply(groupId, commentId, new CommentReplyRequest(replyMessage.trim()));
        return "redirect:/hobbygroups/dashboard";
    }

    // group dashboard: welcome header, the group's events, and questions/comments
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Long groupId = UiSession.requireId(session, "group");
        model.addAttribute("group", hobbyGroupService.getProfile(groupId));
        model.addAttribute("events", eventService.browse(groupId, null));
        model.addAttribute("comments", commentService.listForHobbyGroup(groupId));
        return "group/dashboard";
    }

    // create an event: show the form
    @GetMapping("/event-form")
    public String showEventForm(HttpSession session) {
        UiSession.requireId(session, "group");
        return "group/event-form";
    }

    // create an event: handle the submitted form
    @PostMapping("/events")
    public String createEvent(
            @RequestParam String name,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime time,
            @RequestParam String location,
            @RequestParam(required = false) String description,
            HttpSession session,
            Model model) {
        Long groupId = UiSession.requireId(session, "group");

        String cleanName = name.trim();
        String cleanLocation = location.trim();
        String cleanDescription = description == null ? null : description.trim();

        String error = validateEventFields(cleanName, cleanLocation, cleanDescription);
        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("name", cleanName);
            model.addAttribute("time", time.toString());
            model.addAttribute("location", cleanLocation);
            model.addAttribute("description", cleanDescription);
            return "group/event-form";
        }

        // the form has no interest or status fields: events use the group's interest and start as PUBLISHED
        HobbyGroupResponse group = hobbyGroupService.getProfile(groupId);
        eventService.create(groupId, new EventRequest(
                cleanName, cleanDescription, group.interest(), cleanLocation, time, "PUBLISHED"));
        return "redirect:/hobbygroups/dashboard";
    }

    // cancel (delete) an event; the dashboard asks for confirmation before submitting
    @PostMapping("/events/{eventId}/cancel")
    public String cancelEvent(@PathVariable Long eventId, HttpSession session,
            RedirectAttributes redirectAttributes) {
        Long groupId = UiSession.requireId(session, "group");
        String name = eventService.delete(groupId, eventId);
        // flash attributes survive exactly one redirect, so the pop-up shows only once
        redirectAttributes.addFlashAttribute("popup", "\"" + name + "\" has been cancelled and deleted.");
        return "redirect:/hobbygroups/dashboard";
    }

        // small view models for the calendar grid ]
    public record CalendarEvent(Long id, String name, String timeLabel, String status) {
    }

    public record CalendarDay(int dayOfMonth, boolean inMonth, boolean today, List<CalendarEvent> events) {
    }

    private static final DateTimeFormatter TIME_LABEL = DateTimeFormatter.ofPattern("h:mm a", Locale.US);
    private static final DateTimeFormatter MONTH_LABEL = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.US);

    //shows the current month by default, or ?month=yyyy-MM
    @GetMapping("/calendar")
    public String calendar(@RequestParam(required = false) String month, HttpSession session, Model model) {
        Long groupId = UiSession.requireId(session, "group");

        YearMonth shown = YearMonth.now();
        if (month != null && !month.isBlank()) {
            try {
                shown = YearMonth.parse(month.trim());
            } catch (DateTimeParseException e) {
                // bad value in the URL: fall back to the current month
            }
        }

        // group this group's events by date, earliest first within each day
        Map<LocalDate, List<CalendarEvent>> eventsByDate = new HashMap<>();
        eventService.browse(groupId, null).stream()
                .sorted(Comparator.comparing((EventResponse e) -> LocalDateTime.parse(e.time())))
                .forEach(e -> {
                    LocalDateTime start = LocalDateTime.parse(e.time());
                    eventsByDate.computeIfAbsent(start.toLocalDate(), d -> new ArrayList<>())
                            .add(new CalendarEvent(e.id(), e.name(), start.format(TIME_LABEL), e.status()));
                });

        // build the grid
        LocalDate today = LocalDate.now();
        LocalDate first = shown.atDay(1);
        LocalDate cursor = first.minusDays(first.getDayOfWeek().getValue() % 7);
        List<List<CalendarDay>> weeks = new ArrayList<>();
        while (!cursor.isAfter(shown.atEndOfMonth())) {
            List<CalendarDay> week = new ArrayList<>();
            for (int i = 0; i < 7; i++) {
                week.add(new CalendarDay(
                        cursor.getDayOfMonth(),
                        YearMonth.from(cursor).equals(shown),
                        cursor.equals(today),
                        eventsByDate.getOrDefault(cursor, List.of())));
                cursor = cursor.plusDays(1);
            }
            weeks.add(week);
        }

        model.addAttribute("monthLabel", shown.format(MONTH_LABEL));
        model.addAttribute("prevMonth", shown.minusMonths(1).toString()); 
        model.addAttribute("nextMonth", shown.plusMonths(1).toString());
        model.addAttribute("isCurrentMonth", shown.equals(YearMonth.now()));
        model.addAttribute("weeks", weeks);
        return "group/calendar";
    }

    // edit account: show the form prefilled with the group's current details
    @GetMapping("/edit")
    public String showAccountForm(HttpSession session, Model model) {
        Long groupId = UiSession.requireId(session, "group");
        model.addAttribute("form", hobbyGroupService.getProfile(groupId));
        model.addAttribute("interests", Interest.values());
        return "group/edit";
    }

    // edit account: handle the submitted form
    @PostMapping("/edit")
    public String updateAccount(
            @Valid @ModelAttribute("form") HobbyGroupUpdateRequest form,
            BindingResult bindingResult,
            HttpSession session,
            Model model,
            RedirectAttributes redirectAttributes) {
        Long groupId = UiSession.requireId(session, "group");

        if (bindingResult.hasErrors()) {
            model.addAttribute("interests", Interest.values());
            model.addAttribute("error", "Please fix the errors below and try again.");
            return "group/edit";
        }

        HobbyGroupResponse updated;
        try {
            updated = hobbyGroupService.updateProfile(groupId, new HobbyGroupUpdateRequest(
                    form.name().trim(), form.email().trim(), form.interest(), form.bio() == null ? null : form.bio().trim()));
        } catch (ConflictException e) {
            // e.g. the new email is already used by another group
            model.addAttribute("interests", Interest.values());
            model.addAttribute("error", e.getMessage());
            return "group/edit";
        }

        // keep the session in sync so the new name shows up right away
        session.setAttribute("userName", updated.name());
        redirectAttributes.addFlashAttribute("popup", "Your account details have been updated.");
        return "redirect:/hobbygroups/dashboard";
    }
}
