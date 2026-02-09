package com.user.bonususerprofileapi.controller.user;

import com.user.bonususerprofileapi.umodel.user.UserProfile;
import com.user.bonususerprofileapi.rmodel.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * REST Controller for User Profile Management API
 * All responses are wrapped in ApiResponse for consistency
 */
@RestController
@RequestMapping("/api/users")
public class UserProfileController {

    // In-memory storage for user profiles
    private List<UserProfile> users = new ArrayList<>();
    private Long nextId = 1L;

    /**
     * Constructor - Initialize with sample users
     */
    public UserProfileController() {
        users.add(new UserProfile(nextId++, "john_doe", "john@msn.com", "John Doe", 28, "USA", "Software developer passionate about Java and Spring Boot", true));
        users.add(new UserProfile(nextId++, "jane_smith", "jane@gmail.com", "Jane Smith", 32, "Canada", "Data scientist and AI enthusiast", true));
        users.add(new UserProfile(nextId++, "mike_johnson", "mike@email.com", "Mike Johnson", 25, "UK", "Frontend developer specializing in React", true));
        users.add(new UserProfile(nextId++, "sara_wilson", "sara@ymail.com", "Sara Wilson", 29, "Australia", "DevOps engineer and cloud architect", false));
        users.add(new UserProfile(nextId++, "alex_brown", "alex@yahoo.com", "Alex Brown", 35, "USA", "Full-stack developer with 10 years experience", true));
        users.add(new UserProfile(nextId++, "emma_davis", "emma@sbcglobal.com", "Emma Davis", 27, "Germany", "Mobile app developer for iOS and Android", true));
        users.add(new UserProfile(nextId++, "chris_lee", "chris@gmail.com", "Chris Lee", 31, "Singapore", "Backend engineer specializing in microservices", false));
        users.add(new UserProfile(nextId++, "lisa_taylor", "lisa@mail.com", "Lisa Taylor", 26, "USA", "UI/UX designer and creative thinker", true));
    }

    /**
     * GET /api/users
     * Get all user profiles
     * Status: 200 OK
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserProfile>>> getAllUsers() {
        ApiResponse<List<UserProfile>> response = ApiResponse.success(
            "Retrieved all user profiles successfully",
            users
        );
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/users/{userId}
     * Get user profile by ID
     * Status: 200 OK if found, 404 NOT FOUND if not found
     */
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> getUserById(@PathVariable Long userId) {
        Optional<UserProfile> user = users.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();
        
        if (user.isPresent()) {
            ApiResponse<UserProfile> response = ApiResponse.success(
                "User profile retrieved successfully",
                user.get()
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<UserProfile> response = ApiResponse.error(
                "User profile not found with ID: " + userId
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * GET /api/users/search/username/{username}
     * Search user by username (exact match, case-insensitive)
     * Status: 200 OK
     */
    @GetMapping("/search/username/{username}")
    public ResponseEntity<ApiResponse<UserProfile>> searchByUsername(@PathVariable String username) {
        Optional<UserProfile> user = users.stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst();
        
        if (user.isPresent()) {
            ApiResponse<UserProfile> response = ApiResponse.success(
                "User found with username: " + username,
                user.get()
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<UserProfile> response = ApiResponse.error(
                "No user found with username: " + username
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * GET /api/users/search/country/{country}
     * Get all users from a specific country
     * Status: 200 OK
     */
    @GetMapping("/search/country/{country}")
    public ResponseEntity<ApiResponse<List<UserProfile>>> searchByCountry(@PathVariable String country) {
        List<UserProfile> matchingUsers = users.stream()
                .filter(u -> u.getCountry().equalsIgnoreCase(country))
                .toList();
        
        String message = matchingUsers.isEmpty() 
            ? "No users found from " + country
            : "Found " + matchingUsers.size() + " user(s) from " + country;
        
        ApiResponse<List<UserProfile>> response = ApiResponse.success(message, matchingUsers);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/users/search/age-range?min={min}&max={max}
     * Get users within age range
     * Status: 200 OK
     */
    @GetMapping("/search/age-range")
    public ResponseEntity<ApiResponse<List<UserProfile>>> searchByAgeRange(
            @RequestParam int min,
            @RequestParam int max) {
        
        List<UserProfile> matchingUsers = users.stream()
                .filter(u -> u.getAge() >= min && u.getAge() <= max)
                .toList();
        
        String message = matchingUsers.isEmpty()
            ? "No users found in age range " + min + "-" + max
            : "Found " + matchingUsers.size() + " user(s) in age range " + min + "-" + max;
        
        ApiResponse<List<UserProfile>> response = ApiResponse.success(message, matchingUsers);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/users/active
     * Get all active users
     * Status: 200 OK
     */
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<UserProfile>>> getActiveUsers() {
        List<UserProfile> activeUsers = users.stream()
                .filter(UserProfile::isActive)
                .toList();
        
        ApiResponse<List<UserProfile>> response = ApiResponse.success(
            "Retrieved " + activeUsers.size() + " active user(s)",
            activeUsers
        );
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/users/inactive
     * Get all inactive users
     * Status: 200 OK
     */
    @GetMapping("/inactive")
    public ResponseEntity<ApiResponse<List<UserProfile>>> getInactiveUsers() {
        List<UserProfile> inactiveUsers = users.stream()
                .filter(u -> !u.isActive())
                .toList();
        
        ApiResponse<List<UserProfile>> response = ApiResponse.success(
            "Retrieved " + inactiveUsers.size() + " inactive user(s)",
            inactiveUsers
        );
        return ResponseEntity.ok(response);
    }

    /**
     * POST /api/users
     * Create new user profile
     * Status: 201 CREATED
     */
    @PostMapping
    public ResponseEntity<ApiResponse<UserProfile>> createUser(@RequestBody UserProfile user) {
        // Check if username already exists
        boolean usernameExists = users.stream()
                .anyMatch(u -> u.getUsername().equalsIgnoreCase(user.getUsername()));
        
        if (usernameExists) {
            ApiResponse<UserProfile> response = ApiResponse.error(
                "Username '" + user.getUsername() + "' already exists"
            );
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }
        
        user.setUserId(nextId++);
        users.add(user);
        
        ApiResponse<UserProfile> response = ApiResponse.success(
            "User profile created successfully",
            user
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * PUT /api/users/{userId}
     * Update user profile
     * Status: 200 OK if updated, 404 NOT FOUND if not found
     */
    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> updateUser(
            @PathVariable Long userId, 
            @RequestBody UserProfile updatedUser) {
        
        Optional<UserProfile> existingUser = users.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();
        
        if (existingUser.isPresent()) {
            UserProfile user = existingUser.get();
            user.setUsername(updatedUser.getUsername());
            user.setEmail(updatedUser.getEmail());
            user.setFullName(updatedUser.getFullName());
            user.setAge(updatedUser.getAge());
            user.setCountry(updatedUser.getCountry());
            user.setBio(updatedUser.getBio());
            user.setActive(updatedUser.isActive());
            
            ApiResponse<UserProfile> response = ApiResponse.success(
                "User profile updated successfully",
                user
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<UserProfile> response = ApiResponse.error(
                "User profile not found with ID: " + userId
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * PATCH /api/users/{userId}/activate
     * Activate user profile
     * Status: 200 OK if activated, 404 NOT FOUND if not found
     */
    @PatchMapping("/{userId}/activate")
    public ResponseEntity<ApiResponse<UserProfile>> activateUser(@PathVariable Long userId) {
        Optional<UserProfile> existingUser = users.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();
        
        if (existingUser.isPresent()) {
            UserProfile user = existingUser.get();
            
            if (user.isActive()) {
                ApiResponse<UserProfile> response = ApiResponse.success(
                    "User profile is already active",
                    user
                );
                return ResponseEntity.ok(response);
            }
            
            user.setActive(true);
            
            ApiResponse<UserProfile> response = ApiResponse.success(
                "User profile activated successfully",
                user
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<UserProfile> response = ApiResponse.error(
                "User profile not found with ID: " + userId
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * PATCH /api/users/{userId}/deactivate
     * Deactivate user profile
     * Status: 200 OK if deactivated, 404 NOT FOUND if not found
     */
    @PatchMapping("/{userId}/deactivate")
    public ResponseEntity<ApiResponse<UserProfile>> deactivateUser(@PathVariable Long userId) {
        Optional<UserProfile> existingUser = users.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();
        
        if (existingUser.isPresent()) {
            UserProfile user = existingUser.get();
            
            if (!user.isActive()) {
                ApiResponse<UserProfile> response = ApiResponse.success(
                    "User profile is already inactive",
                    user
                );
                return ResponseEntity.ok(response);
            }
            
            user.setActive(false);
            
            ApiResponse<UserProfile> response = ApiResponse.success(
                "User profile deactivated successfully",
                user
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<UserProfile> response = ApiResponse.error(
                "User profile not found with ID: " + userId
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * DELETE /api/users/{userId}
     * Delete user profile
     * Status: 200 OK if deleted (with message), 404 NOT FOUND if not found
     */
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long userId) {
        boolean removed = users.removeIf(u -> u.getUserId().equals(userId));
        
        if (removed) {
            ApiResponse<Void> response = ApiResponse.success(
                "User profile deleted successfully"
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<Void> response = ApiResponse.error(
                "User profile not found with ID: " + userId
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
}