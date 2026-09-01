package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.auth.AuthResponse;
import com.radian1001.projects.Lovable_clone.dto.auth.LoginRequest;
import com.radian1001.projects.Lovable_clone.dto.auth.SignupRequest;
import com.radian1001.projects.Lovable_clone.entity.User;
import com.radian1001.projects.Lovable_clone.error.BadRequestException;
import com.radian1001.projects.Lovable_clone.mapper.UserMapper;
import com.radian1001.projects.Lovable_clone.repositories.UserRepository;
import com.radian1001.projects.Lovable_clone.security.AuthUtil;
import com.radian1001.projects.Lovable_clone.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final AuthUtil authUtil;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse signup(SignupRequest request) {
        //first we are checking if the user already exists in the database
        //if the user exists, we will return an error response
        //if the user does not exist, we will create a new user and return a success

        String username = request.username();
        String name = request.name();
        String password = request.password();

        userRepository.findByUsername(username).ifPresent(
                usernameAlreadyExists-> {throw
                    new BadRequestException("User with username " + username + " already exists");
                });

        User user = User.builder()
                    .username(username)
                    .name(name)
                    .password(passwordEncoder.encode(password))
                    .build();

        userRepository.save(user);
        String token= authUtil.generateAccessToken(user);
        return new AuthResponse(token, userMapper.toProfileResponseFromUserEntity(user));
    }

    @Override
    public AuthResponse login(LoginRequest login) {
        Authentication authentication = authenticationManager.authenticate(
             new UsernamePasswordAuthenticationToken(login.username(), login.password())
        );
        User user = (User) authentication.getPrincipal();
        String token = authUtil.generateAccessToken(user);
        return new  AuthResponse(token, userMapper.toProfileResponseFromUserEntity(user));
    }
}
