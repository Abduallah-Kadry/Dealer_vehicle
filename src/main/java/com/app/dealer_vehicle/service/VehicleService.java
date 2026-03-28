package com.app.dealer_vehicle.service;

import com.app.dealer_vehicle.config.SecurityConfig.CurrentUserResolver;
import com.app.dealer_vehicle.entity.DealerProfile;
import com.app.dealer_vehicle.entity.Vehicle;
import com.app.dealer_vehicle.repository.DealerRepository;
import com.app.dealer_vehicle.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final DealerRepository dealerRepository;
    private final CurrentUserResolver currentUserResolver;

//    @Transactional(readOnly = true)
//    public List<Vehicle> getCurrentDealerVehicles() {
//        UUID currentUserId = currentUserResolver.getCurrentUserId();
//
//        DealerProfile dealerProfile = dealerRepository.findByUserId(currentUserId)
//                .orElseThrow(() -> new IllegalStateException("No dealer profile found for current user"));
//
//        List<Vehicle> vehicles = vehicleRepository.findByDealerId(currentUserId);
//        log.info("Found {} vehicles for dealer with user ID: {}", vehicles.size(), currentUserId);
//
//        return vehicles;
//    }
//
//    @Transactional(readOnly = true)
//    public List<Vehicle> getCurrentDealerVehiclesByTenant() {
//        UUID currentUserId = currentUserResolver.getCurrentUserId();
//
//        DealerProfile dealerProfile = dealerRepository.findByUserId(currentUserId)
//                .orElseThrow(() -> new IllegalStateException("No dealer profile found for current user"));
//
//        List<Vehicle> vehicles = vehicleRepository.findByTenantId(dealerProfile.getTenant_id());
//        log.info("Found {} vehicles for tenant ID: {}", vehicles.size(), dealerProfile.getTenant_id());
//
//        return vehicles;
//    }

//   todo find a dealer then attach the vehicle to it
//    @Transactional
//    public Vehicle createVehicle(Vehicle vehicle) {
//        UUID currentUserId = currentUserResolver.getCurrentUserId();
//
//        DealerProfile dealerProfile = dealerRepository.findByUserId(currentUserId)
//                .orElseThrow(() -> new IllegalStateException("No dealer profile found for current user"));
//
//
//        vehicle.setDealerId(currentUserId);
//        vehicle.setTenantId(dealerProfile.getTenant_id());
//
//        Vehicle savedVehicle = vehicleRepository.save(vehicle);
//        log.info("Created vehicle with ID: {} for dealer: {}", savedVehicle.getId(), currentUserId);
//
//        return savedVehicle;
//    }

    @Transactional
    public void deleteVehicle(UUID vehicleId) {
        UUID currentUserId = currentUserResolver.getCurrentUserId();
        
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found with ID: " + vehicleId));
        
        if (!vehicle.getDealer().getId().equals(currentUserId)) {
            throw new IllegalStateException("You can only delete your own vehicles");
        }
        
        vehicleRepository.delete(vehicle);
        log.info("Deleted vehicle with ID: {} by dealer: {}", vehicleId, currentUserId);
    }
}
