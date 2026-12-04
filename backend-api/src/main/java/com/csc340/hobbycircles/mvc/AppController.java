package com.csc340.hobbycircles.mvc;

import java.io.IOException;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import com.csc340.hobbycircles.dto.HobbyGroupRegistrationRequest;
import com.csc340.hobbycircles.dto.HobbyGroupResponse;
import com.csc340.hobbycircles.dto.IndividualRegistrationRequest;
import com.csc340.hobbycircles.dto.IndividualResponse;
import com.csc340.hobbycircles.entity.Interest;
import com.csc340.hobbycircles.service.BadRequestException;
import com.csc340.hobbycircles.service.ConflictException;
import com.csc340.hobbycircles.service.HobbyGroupService;
import com.csc340.hobbycircles.service.IndividualService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.ui.Model;


@Controller 
public class AppController {
    private final IndividualService individualService;
    private final HobbyGroupService hobbyGroupService;

    public AppController(IndividualService individualService, HobbyGroupService hobbyGroupService) {
        this.individualService = individualService;
        this.hobbyGroupService = hobbyGroupService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("groups", hobbyGroupService.browse(null));
        return "public/index";
    }

    @GetMapping("/login")
    public String login() {
        return "public/login";
    }

    @PostMapping("/login")
    public String authenticate(
            @RequestParam String role,
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session) {
        if ("group".equalsIgnoreCase(role)) {
            HobbyGroupResponse hobbyGroup = hobbyGroupService.authenticate(email, password);
            session.setAttribute("userId", hobbyGroup.id());
            session.setAttribute("userRole", "group");
            session.setAttribute("userName", hobbyGroup.name());
            return "redirect:/hobbygroups/dashboard";
        }
        if (!"individual".equalsIgnoreCase(role)) {
            throw new BadRequestException("Choose a valid account type.");
        }
        IndividualResponse individual = individualService.authenticate(email, password);
        session.setAttribute("userId", individual.id());
        session.setAttribute("userRole", "individual");
        session.setAttribute("userName", individual.name());
        return "redirect:/individuals/dashboard";
    }

    // register as individual 
    @GetMapping("/register/individual")
    public String registerIndividual() {
        return "public/individual-register";
    }

    @PostMapping("/register/individual")
    public String createIndividual(@Valid IndividualRegistrationRequest request, HttpSession session) {
        IndividualResponse individual = individualService.register(request);
        setSession(session, individual.id(), "individual", individual.name());
        return "redirect:/individuals/dashboard";
    }

    // register chooser: links to the individual and group registration forms
    @GetMapping("/register")
    public String register() {
        return "public/register";
    }

    // register as group
    @GetMapping("/register/group")
    public String showGroupRegistrationForm(Model model) {
        model.addAttribute("interests", Interest.values());
        return "public/group-register";
    }

    @PostMapping("/register/group")
    public String registerGroup(
            @Valid @ModelAttribute("form") HobbyGroupRegistrationRequest form,
            BindingResult bindingResult,
            Model model,
            @RequestParam(name = "profilePicture", required = false) MultipartFile profilePicture,
            HttpSession session) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("interests", Interest.values());
            model.addAttribute("error", "Please fix the errors below and try again.");
            return "public/group-register";
        }
        HobbyGroupResponse hobbyGroup;
        try {
            hobbyGroup = hobbyGroupService.register(form);
        } catch (ConflictException | BadRequestException e) {
            model.addAttribute("interests", Interest.values());
            model.addAttribute("error", e.getMessage());
            return "public/group-register";
        }
         if (profilePicture != null && !profilePicture.isEmpty()) {
            try {
                hobbyGroupService.updateProfilePicture(
                        hobbyGroup.id(), profilePicture.getBytes(), profilePicture.getContentType());
            } catch (IOException exception) {
                throw new BadRequestException("The profile picture could not be read.");
            }
        }
        setSession(session, hobbyGroup.id(), "group", hobbyGroup.name());
        return "redirect:/hobbygroups/dashboard";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    //used for registration endpoints 
    private void setSession(HttpSession session, Long id, String role, String name) {
        session.setAttribute("userId", id);
        session.setAttribute("userRole", role);
        session.setAttribute("userName", name);
    }

    // used for browsing groups and viewing group page
    @GetMapping("/group/{id}/picture")
    @ResponseBody
    public ResponseEntity<StreamingResponseBody> groupPicture(@PathVariable Long id, HttpServletResponse response) throws IOException {
        response.setContentType(hobbyGroupService.getProfilePictureContentType(id));
        StreamingResponseBody body = output -> hobbyGroupService.writeProfilePicture(id, output);
        return ResponseEntity.ok(body);
    }


}
