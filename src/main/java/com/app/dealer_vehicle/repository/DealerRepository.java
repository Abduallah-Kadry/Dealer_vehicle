package com.app.dealer_vehicle.repository;


import com.app.dealer_vehicle.entity.AdminProfile;
import com.app.dealer_vehicle.entity.DealerProfile;
import com.app.dealer_vehicle.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface DealerRepository extends JpaRepository<DealerProfile, Long> {

//    Optional<DealerProfile> findByUserId(UUID user_id);
}
