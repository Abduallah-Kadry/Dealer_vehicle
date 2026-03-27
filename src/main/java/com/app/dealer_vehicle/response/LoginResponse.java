package com.app.dealer_vehicle.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {
    private String token;
    private UserDetails user;
    
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class UserDetails {
        private UUID id;
        private String name;
        private String email;
        private List<String> roles;
    }
}
