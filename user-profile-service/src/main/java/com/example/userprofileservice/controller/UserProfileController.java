package com.example.userprofileservice.controller;

import com.example.userprofileservice.entity.UserProfile;
import com.example.userprofileservice.service.UserProfileService;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserProfileController {
	@Autowired
    private UserProfileService service;

    @GetMapping("/{id}")
    public UserProfile getUser(@PathVariable Long id) {
        return service.getUserProfile(id);
    }
}
