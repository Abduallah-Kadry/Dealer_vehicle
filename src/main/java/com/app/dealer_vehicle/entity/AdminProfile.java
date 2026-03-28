package com.app.dealer_vehicle.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
public class AdminProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Back-reference removed - FetchType.LAZY doesn't work on non-owning side of @OneToOne
    // Access User through User.adminProfile instead
}
