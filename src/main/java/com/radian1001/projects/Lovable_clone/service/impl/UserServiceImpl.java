package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.auth.ProfileResponse;
import com.radian1001.projects.Lovable_clone.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Override
    public ProfileResponse getProfile(Long userId) {
        return new ProfileResponse(
                userId,
                "User " + userId,
                "user" + userId + "@example.com",
                "https://api.dicebear.com/7.x/initials/svg?seed=User" + userId
        );
    }
}
