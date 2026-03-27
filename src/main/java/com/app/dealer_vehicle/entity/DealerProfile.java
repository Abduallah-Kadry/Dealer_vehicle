package com.app.dealer_vehicle.entity;


import com.app.dealer_vehicle.enums.SubscriptionType;
import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
public class DealerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UUID tenant_id;
    private SubscriptionType subscriptionType ;

    // No back-reference to User to avoid circular loading
}
