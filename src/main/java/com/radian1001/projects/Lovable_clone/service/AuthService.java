package com.radian1001.projects.Lovable_clone.service;

import com.radian1001.projects.Lovable_clone.dto.auth.AuthResponse;
import com.radian1001.projects.Lovable_clone.dto.auth.LoginRequest;
import com.radian1001.projects.Lovable_clone.dto.auth.SignupRequest;

/**
 * Authentication service contract used by the API layer.
 *
 * Why this class exists:
 * It separates authentication business rules from HTTP controller code.
 *
 * Where it is used:
 * Injected into {@code AuthController} for signup and login requests.
 *
 * TODO:
 * Add a concrete implementation for password hashing, duplicate-user checks,
 * and token/session generation.
 */
public interface AuthService {
     /**
      * Registers a new user and returns the authentication response.
      *
      * Where it is used:
      * Called by {@code AuthController.signup(...)}.
      */
     AuthResponse signup(SignupRequest request);

     /**
      * Authenticates a user and returns the login response.
      *
      * Where it is used:
      * Called by {@code AuthController.login(...)}.
      */
     AuthResponse login(LoginRequest login);
}
