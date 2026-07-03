package com.radian1001.projects.Lovable_clone.controller;


import com.radian1001.projects.Lovable_clone.dto.auth.AuthResponse;
import com.radian1001.projects.Lovable_clone.dto.auth.LoginRequest;
import com.radian1001.projects.Lovable_clone.dto.auth.ProfileResponse;
import com.radian1001.projects.Lovable_clone.dto.auth.SignupRequest;
import com.radian1001.projects.Lovable_clone.service.AuthService;
import com.radian1001.projects.Lovable_clone.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for authentication and current-user profile endpoints.
 *
 * Why this class exists:
 * It receives auth-related HTTP requests and delegates business logic to service contracts.
 *
 * Where it is used:
 * Called by frontend or API clients through the {@code /api/auth} routes.
 *
 * TODO:
 * Replace the hardcoded user id in {@code getProfile()} with the authenticated principal.
 */
@RestController
@RequestMapping("/api/auth/")
public class AuthController {
    // Service used to perform signup and login business logic.
    private final AuthService authService;

    // Service used to load the current user's profile data.
    private final UserService userService;

    @Autowired
    public AuthController(AuthService authService,UserService userService){
        this.authService=authService;
        this.userService= userService;
    }


    /**
     * Handles user registration requests.
     *
     * Why this method exists:
     * The client needs a public endpoint to submit signup data and receive the auth response.
     *
     * Where it is used:
     * Called by the signup flow on {@code POST /api/auth/signup}.
     *
     * TODO:
     * Add request validation and explicit duplicate-username handling.
     */
    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(SignupRequest request){
        return ResponseEntity.ok(authService.signup(request));
    }

    /**
     * Handles login requests.
     *
     * Why this method exists:
     * Authentication is an action that validates credentials and returns an auth payload.
     *
     * Where it is used:
     * Called by the login flow on {@code POST /api/auth/login}.
     *
     * TODO:
     * Add rate limiting and standardized authentication failure responses.
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(LoginRequest request){
        return ResponseEntity.ok(authService.login(request));
    }

    /**
     * Returns the profile of the current user.
     *
     * Why this method exists:
     * The frontend usually needs a lightweight endpoint to hydrate user state after login.
     *
     * Where it is used:
     * Intended for the profile/bootstrap flow on {@code GET /api/auth/me}.
     *
     * TODO:
     * Replace the temporary hardcoded user id with the authenticated user id from security.
     */
    @GetMapping("/me")
    public ResponseEntity<ProfileResponse> getProfile(){
         Long userId=1L;
         return ResponseEntity.ok(userService.getProfile(userId));
    }
}
