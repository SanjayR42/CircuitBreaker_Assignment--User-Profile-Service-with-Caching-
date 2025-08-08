package com.example.userprofileservice.service;

import com.example.userprofileservice.entity.UserProfile;
import com.example.userprofileservice.repository.UserProfileRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserProfileService {
	
	@Autowired
    private UserProfileRepository repository;

    @CircuitBreaker(name = "userProfileCB", fallbackMethod = "getUserFromCache")
    public UserProfile getUserProfile(Long id) {
        // Simulating DB delay/failure
        if (Math.random() > 0.7) {
            throw new RuntimeException("Database timeout!");
        }
        UserProfile profile = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        saveUserToCache(profile); // update cache
        return profile;
    }

    @Cacheable(value = "userProfiles", key = "#id")
    public UserProfile getUserFromCache(Long id, Throwable ex) {
        System.out.println("Fallback: Returning from cache due to: " + ex.getMessage());
        return null; // Could return a default profile here
    }

    @CachePut(value = "userProfiles", key = "#profile.id")
    public UserProfile saveUserToCache(UserProfile profile) {
        return profile;
    }
}
