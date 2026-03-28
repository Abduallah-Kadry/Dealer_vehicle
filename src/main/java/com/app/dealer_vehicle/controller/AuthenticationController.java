package com.app.dealer_vehicle.controller;

import com.app.dealer_vehicle.exception.AuthenticationException;
import com.app.dealer_vehicle.request.AuthenticationRequest;
import com.app.dealer_vehicle.request.RegisterRequest;
import com.app.dealer_vehicle.response.ApiResponse;
import com.app.dealer_vehicle.response.LoginResponse;
import com.app.dealer_vehicle.service.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("${app.paths.api-base}${app.paths.api-version}${app.paths.auth-base}")
@Tag(name = "Authentication REST API Endpoints", description = "Operations related to register & login")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    private final long jwtExpirationSeconds;


    public AuthenticationController(AuthenticationService authenticationService,
                                    @Value("${jwt.expiration}") long jwtExpirationSeconds) {
        this.authenticationService = authenticationService;
        this.jwtExpirationSeconds = jwtExpirationSeconds;
    }

    @Operation(summary = "Register a User", description = "register a new User")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody RegisterRequest registerRequest) {
        authenticationService.register(registerRequest);
        return ResponseEntity.ok()
                .body(new ApiResponse<>(HttpStatus.CREATED, "Registered successfully",
                        null));
    }

    @Operation(summary = "Login a User", description = "Submit email & password to authenticate a User")
    @ResponseStatus(HttpStatus.OK)
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse.UserDetails>> login(@Valid @RequestBody AuthenticationRequest authenticationRequest) throws AuthenticationException {

        LoginResponse loginResponse = authenticationService.login(authenticationRequest);

        ResponseCookie cookie = ResponseCookie.from("jwt", loginResponse.getToken())
                .httpOnly(true)
                .secure(false) // change to true if using HTTPS in production
                .path("/")
                .maxAge(jwtExpirationSeconds / 1000)
                .sameSite("Lax")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(new ApiResponse<>(HttpStatus.OK, "login successfully",
                        loginResponse.getUser()));

    }

    @Operation(summary = "Logout", description = "Logout user")
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletResponse response) {

        ResponseCookie cookie = ResponseCookie.from("jwt", "")
                .httpOnly(true)
                .secure(false) // change to true if using HTTPS
                .path("/")
                .maxAge(0) // 1 day
                .sameSite("Lax")
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        return ResponseEntity.noContent().build();
    }
}
