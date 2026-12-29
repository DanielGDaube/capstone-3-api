package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/profile")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ProfileController {

    // 2 private fields
    private final ProfileService profileService;
    private final UserService userService;

    // constructor injects profileService and userService
    public ProfileController(ProfileService profileService, UserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }

    // Gets the current users profile
    @GetMapping
    public Profile getProfile(Principal principal){
        String userName = principal.getName();

        User user = userService.getByUserName(userName);
        int userId = user.getId();

        Profile profile = profileService.getById(userId);

        if (profile == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        return profile;
    }

    // Updates the current users profile
    @PutMapping
    public Profile updateProfile(@RequestBody Profile profile, Principal principal){
        String userName = principal.getName();

        User user = userService.getByUserName(userName);
        int userId = user.getId();

        if (profileService.getById(userId) == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        return profileService.update(userId, profile);
    }
}
