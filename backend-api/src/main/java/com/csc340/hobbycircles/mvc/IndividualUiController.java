package com.csc340.hobbycircles.mvc;

import com.csc340.hobbycircles.service.EventService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.csc340.hobbycircles.dto.CommentRequest;
import com.csc340.hobbycircles.dto.EventResponse;
import com.csc340.hobbycircles.dto.HobbyGroupResponse;
import com.csc340.hobbycircles.dto.IndividualUpdateRequest;
import com.csc340.hobbycircles.dto.RsvpEventRequest;
import com.csc340.hobbycircles.entity.Interest;
import com.csc340.hobbycircles.service.CommentService;
import com.csc340.hobbycircles.service.HobbyGroupService;
import com.csc340.hobbycircles.service.IndividualService;
import com.csc340.hobbycircles.service.RsvpService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;


@Controller 
@RequestMapping("/individuals")
public class IndividualUiController {

    private final EventService eventService;
    private final IndividualService individualService;
    private final RsvpService rsvpService;
    private final CommentService commentService;
    private final HobbyGroupService hobbyGroupService;

    public IndividualUiController(
                IndividualService individualService,
                RsvpService rsvpService,
                CommentService commentService, 
                HobbyGroupService hobbyGroupService, EventService eventService){
            this.individualService = individualService;
            this.rsvpService = rsvpService;
            this.commentService = commentService;
            this.hobbyGroupService = hobbyGroupService;
            this.eventService = eventService;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Long individualId = UiSession.requireId(session, "individual");
        model.addAttribute("individual", individualService.getProfile(individualId));
        model.addAttribute("rsvps", rsvpService.listForIndividual(individualId));
        model.addAttribute("comments", commentService.listForIndividual(individualId));
        return "individuals/dashboard";
    }

    // browse hobby groups
    @GetMapping("/browse")
    public String browse( @RequestParam(required = false) Interest interest, Model model) {
        model.addAttribute("groups", hobbyGroupService.browse(interest));
        model.addAttribute("selectedInterest", interest == null ? "" : interest.name());
        return "individuals/browse";
    }

    // get form to edit details
    @GetMapping("/edit")
    public String editDetails(HttpSession session, Model model) {
        model.addAttribute("individual",
                individualService.getProfile(UiSession.requireId(session, "individual")));
        return "individuals/edit";
    }

    // change edits to account
    @PostMapping("/edit")
    public String updateDetails(@Valid IndividualUpdateRequest request, HttpSession session) {
        individualService.updateProfile(UiSession.requireId(session, "individual"), request);
        return "redirect:/individuals/dashboard";
    }

    // view group page
    @GetMapping("/groups/{groupId}")
    public String groupProfile(@PathVariable Long groupId, Model model){
        HobbyGroupResponse group = hobbyGroupService.getProfile(groupId);
        model.addAttribute("group", group);
        model.addAttribute("events", eventService.browse(groupId, null));
        model.addAttribute("comments", commentService.listForHobbyGroup(groupId));
        return "individuals/group-profile";
    }

    // Comment on group page
    @PostMapping("/groups/{groupId}/comment")
    public String comment(@PathVariable Long groupId, @RequestParam String message, HttpSession session) {
        Long individualId = UiSession.requireId(session, "individual");
        commentService.create(individualId, groupId, new CommentRequest(message.trim(), groupId));
        return "redirect:/individuals/groups/" + groupId;
    }

    // view event page
    @GetMapping("/event/{eventId}")
    public String viewEvent(@PathVariable Long eventId, Model model, HttpSession session){
        EventResponse event = eventService.getEvent(eventId);
        long daysUntil = ChronoUnit.DAYS.between(LocalDate.now(), LocalDateTime.parse(event.time()).toLocalDate());
        Long individualId = UiSession.requireId(session, "individual");
        model.addAttribute("event", event);
        model.addAttribute("daysUntil", daysUntil);
        model.addAttribute("isRsvpd", rsvpService.isRsvpd(individualId, eventId));
        return "individuals/event";
    }

    // rsvp to event
    @PostMapping("/event/{eventId}/rsvp")
    public String rsvp(@PathVariable Long eventId, Model model, HttpSession session) {
        Long individualId = UiSession.requireId(session, "individual");
        rsvpService.create(individualId, new RsvpEventRequest(eventId));
        return "redirect:/individuals/event/" + eventId;
    }
    
    // cancel rsvp to event
    @PostMapping("/event/{eventId}/cancel-rsvp")
    public String cancelRsvp(@PathVariable Long eventId, Model model, HttpSession session){
        Long individualId = UiSession.requireId(session, "individual");
        rsvpService.cancelRsvp(individualId, eventId);
        return "redirect:/individuals/event/" + eventId;
    }
    
}
