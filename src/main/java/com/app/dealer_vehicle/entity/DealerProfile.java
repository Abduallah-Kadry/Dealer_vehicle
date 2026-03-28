package com.app.dealer_vehicle.entity;

import com.app.dealer_vehicle.enums.SubscriptionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Builder
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DealerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UUID tenant_id;
    @Builder.Default
    private String subscriptionType = SubscriptionType.BASIC.toString();

    // Back-reference removed - FetchType.LAZY doesn't work on non-owning side of @OneToOne
    // Access User through User.dealerProfile instead

}
