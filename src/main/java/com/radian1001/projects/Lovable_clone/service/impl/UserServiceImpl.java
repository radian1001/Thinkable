package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.auth.ProfileResponse;
import com.radian1001.projects.Lovable_clone.service.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {

    @Override
    public ProfileResponse getProfile(Long userId) {
        return new ProfileResponse(
                userId,
                "User " + userId,
                "user" + userId
        );
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return null;
    }
}
