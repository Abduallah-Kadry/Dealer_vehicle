package com.app.dealer_vehicle.dto;

import com.app.dealer_vehicle.entity.DealerProfile;
import com.app.dealer_vehicle.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DealerWithUserDTO {
    private DealerProfile dealerProfile;
    private User user;
}
