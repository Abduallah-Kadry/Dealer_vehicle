package com.app.dealer_vehicle.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class AdminProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // No back-reference to User to avoid circular loading
}
