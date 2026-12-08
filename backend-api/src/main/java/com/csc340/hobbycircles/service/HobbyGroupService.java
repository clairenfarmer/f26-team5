package com.csc340.hobbycircles.service;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;
import java.util.Locale;

import javax.sql.rowset.serial.SerialBlob;

import org.springframework.core.io.ClassPathResource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.csc340.hobbycircles.dto.HobbyGroupRegistrationRequest;
import com.csc340.hobbycircles.dto.HobbyGroupResponse;
import com.csc340.hobbycircles.dto.HobbyGroupUpdateRequest;
import com.csc340.hobbycircles.entity.HobbyGroup;
import com.csc340.hobbycircles.entity.Interest;
import com.csc340.hobbycircles.repository.HobbyGroupRepository;


@Service
@Transactional
public class HobbyGroupService {
    private final HobbyGroupRepository hobbyGroupRepository;
    private final PasswordEncoder passwordEncoder;
    private static final String DEFAULT_PICTURE_CONTENT_TYPE = "image/jpeg";

    public HobbyGroupService(HobbyGroupRepository hobbyGroupRepository, PasswordEncoder passwordEncoder) {
        this.hobbyGroupRepository = hobbyGroupRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public HobbyGroupResponse register(HobbyGroupRegistrationRequest request) {
       ensureEmailAvailable(request.email());
       if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new BadRequestException("Password must be no more than 72 UTF-8 bytes.");
        }
       
        HobbyGroup hobbyGroup = new HobbyGroup();
        hobbyGroup.setName(request.name());
        hobbyGroup.setEmail(request.email());
        hobbyGroup.setPassword(passwordEncoder.encode(request.password()));
        hobbyGroup.setInterest(request.interest());
        hobbyGroup.setBio(request.bio());

        HobbyGroup savedHobbyGroup = hobbyGroupRepository.save(hobbyGroup);
        return HobbyGroupResponse.from(savedHobbyGroup);
    }

    @Transactional(readOnly = true)
    public HobbyGroupResponse authenticate(String email, String password) {
        HobbyGroup hobbyGroup = hobbyGroupRepository.findByEmailIgnoreCase(email.trim())
                .orElseThrow(() -> new BadRequestException("Invalid email or password."));
        if (!passwordEncoder.matches(password, hobbyGroup.getPassword())) {
            throw new BadRequestException("Invalid email or password.");
        }
        return HobbyGroupResponse.from(hobbyGroup);
    }

    @Transactional(readOnly = true)
    public HobbyGroupResponse getProfile(Long hobbyGroupId) {
        return HobbyGroupResponse.from(findHobbyGroup(hobbyGroupId));
    }

    @Transactional(readOnly = true)
    public List<HobbyGroupResponse> browse(Interest category) {
        List<HobbyGroup> hobbyGroups = category == null
                ? hobbyGroupRepository.findAll()
                : hobbyGroupRepository.findMatchingCategory(category);
        return hobbyGroups.stream()
                .map(HobbyGroupResponse::from)
                .toList();
    }

    public HobbyGroupResponse updateProfile(Long hobbyGroupId, HobbyGroupUpdateRequest request) {
        HobbyGroup hobbyGroup = findHobbyGroup(hobbyGroupId);
        if (!hobbyGroup.getEmail().equalsIgnoreCase(request.email())
                && hobbyGroupRepository.existsByEmailIgnoreCase(request.email())) {
            throw new ConflictException("An account with that email already exists.");
        }
        hobbyGroup.setName(request.name());
        hobbyGroup.setEmail(request.email());
        hobbyGroup.setInterest(request.interest());
        hobbyGroup.setBio(request.bio());
        return HobbyGroupResponse.from(hobbyGroup);
    }

    public void updateProfilePicture(Long hobbyGroupId, byte[] picture, String contentType) {
        HobbyGroup hobbyGroup = findHobbyGroup(hobbyGroupId);
        try {
            hobbyGroup.setProfilePicture(picture == null || picture.length == 0
                    ? null
                    : new SerialBlob(picture));
        } catch (SQLException exception) {
            throw new BadRequestException("The profile picture could not be saved.");
        }
        hobbyGroup.setProfilePictureContentType(
                picture == null || picture.length == 0 ? null : normalizePictureContentType(contentType));
        hobbyGroupRepository.save(hobbyGroup);
    }

    @Transactional(readOnly = true)
    public String getProfilePictureContentType(Long hobbyGroupId) {
        HobbyGroup hobbyGroup = findHobbyGroup(hobbyGroupId);
        return hobbyGroup.getProfilePicture() == null
                ? DEFAULT_PICTURE_CONTENT_TYPE
                : normalizePictureContentType(hobbyGroup.getProfilePictureContentType());
    }

    @Transactional(readOnly = true)
    public void writeProfilePicture(Long hobbyGroupId, OutputStream output) throws IOException {
        HobbyGroup hobbyGroup = findHobbyGroup(hobbyGroupId);
        if (hobbyGroup.getProfilePicture() == null) {
            try (var input = new ClassPathResource("static/images/group-default.jpeg").getInputStream()) {
                input.transferTo(output);
            }
            return;
        }
        try (var input = hobbyGroup.getProfilePicture().getBinaryStream()) {
            input.transferTo(output);
        } catch (SQLException exception) {
            throw new IOException("Unable to read group profile picture.", exception);
        }
    }

    private String normalizePictureContentType(String contentType) {
        if (contentType == null) {
            return DEFAULT_PICTURE_CONTENT_TYPE;
        }
        return switch (contentType.toLowerCase(Locale.ROOT)) {
            case "image/png", "image/gif", "image/webp" -> contentType.toLowerCase(Locale.ROOT);
            default -> DEFAULT_PICTURE_CONTENT_TYPE;
        };
    }

    HobbyGroup findHobbyGroup(Long hobbyGroupId) {
        return hobbyGroupRepository.findById(hobbyGroupId)
                .orElseThrow(() -> new NotFoundException("Hobby group " + hobbyGroupId + " was not found."));
    }

    private void ensureEmailAvailable(String email) {
        if (hobbyGroupRepository.existsByEmailIgnoreCase(email)) {
            throw new ConflictException("An account with that email already exists.");
        }
    }
}
