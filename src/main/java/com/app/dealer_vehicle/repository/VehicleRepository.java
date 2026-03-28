package com.app.dealer_vehicle.repository;

import com.app.dealer_vehicle.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, UUID> {
    
    List<Vehicle> findByDealerId(UUID dealerId);
    
    List<Vehicle> findByTenantId(UUID tenantId);
    
    List<Vehicle> findByDealerIdAndTenantId(UUID dealerId, UUID tenantId);
}
