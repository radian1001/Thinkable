package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.auth.AuthResponse;
import com.radian1001.projects.Lovable_clone.dto.auth.LoginRequest;
import com.radian1001.projects.Lovable_clone.dto.auth.SignupRequest;
import com.radian1001.projects.Lovable_clone.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public AuthResponse signup(SignupRequest request) {
        return null;
    }

    @Override
    public AuthResponse login(LoginRequest login) {
        return null;
    }
}
