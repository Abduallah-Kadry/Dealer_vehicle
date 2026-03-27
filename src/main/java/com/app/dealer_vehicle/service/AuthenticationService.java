package com.app.dealer_vehicle.service;


import com.app.dealer_vehicle.entity.*;
import com.app.dealer_vehicle.exception.InvalidCredentialException;
import com.app.dealer_vehicle.repository.UserRepository;
import com.app.dealer_vehicle.request.AuthenticationRequest;
import com.app.dealer_vehicle.request.RegisterRequest;
import com.app.dealer_vehicle.response.LoginResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AuthenticationService {

    // todo ... when i enter with wrong jwt it says bad then when i enter again with login it says worg creds
    // todo then when i enter new register then login again it says invalid user,password for some resaon

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthenticationService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public void register(RegisterRequest input) {
        if (isEmailTaken(input.getEmail())) {
            throw new RuntimeException("Email already taken");
        }
        User user = buildNewUser(input);
        userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public LoginResponse login(AuthenticationRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

            User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new InvalidCredentialException("Invalid email or password"));

            UserCredintials userCredintials = new UserCredintials(user);

            String jwtToken = jwtService.generateToken(new HashMap<>(), userCredintials);

            // Extract roles from user authorities
            List<String> roles = user.getRoles().stream()
                    .map(Role::getAuthority)
                    .collect(Collectors.toList());

            // Create user details for response
            LoginResponse.UserDetails userDetails = new LoginResponse.UserDetails(
                    user.getId(),
                    user.getName(),
                    user.getEmail(),
                    roles
            );

            return new LoginResponse(jwtToken, userDetails);

        } catch (Exception e) {
            throw new InvalidCredentialException("Invalid email or password");
        }
    }

    private boolean isEmailTaken(String email) {
        return userRepository.findByEmail(email).isPresent();
    }

    private User buildNewUser(RegisterRequest input) {
        User user = new User();
        user.setName(input.getName());
        user.setEmail(input.getEmail());
        user.setPassword(passwordEncoder.encode(input.getPassword()));
        user.setRoles(initialAuthority(user));
        return user;
    }

    private Set<Role> initialAuthority(User user) {
        boolean isFirstUser = userRepository.count() == 0;
        Set<Role> authorities = new HashSet<>();

        authorities.add(new Role("ROLE_DEALER"));
        if (isFirstUser) {
            authorities.add(new Role("ROLE_ADMIN"));
            AdminProfile adminProfile = new AdminProfile();
            user.setAdminProfile(adminProfile);

        } else {
            DealerProfile dealerProfile = new DealerProfile();
            dealerProfile.setTenant_id(UUID.randomUUID());
            user.setDealerProfile(dealerProfile);
        }
        return authorities;
    }


}