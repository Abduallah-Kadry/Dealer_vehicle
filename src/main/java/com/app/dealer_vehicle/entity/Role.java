package com.app.dealer_vehicle.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class Role implements GrantedAuthority {

    private String role;

    @Override
    public @Nullable String getAuthority() {
        return role;
    }

}
