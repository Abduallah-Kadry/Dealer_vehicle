//package com.app.dealer_vehicle.controller;
//
//import com.app.dealer_vehicle.entity.Vehicle;
//import com.app.dealer_vehicle.service.VehicleService;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.UUID;
//
//@Slf4j
//@RequiredArgsConstructor
//@RestController
//@RequestMapping("/api/vehicles")
//public class VehicleController {
//
//    private final VehicleService vehicleService;
//
//    @GetMapping("/my-vehicles")
//    @PreAuthorize("hasRole('DEALER')")
//    public ResponseEntity<List<Vehicle>> getCurrentDealerVehicles() {
//        List<Vehicle> vehicles = vehicleService.getCurrentDealerVehicles();
//        return ResponseEntity.ok(vehicles);
//    }
//
//    @GetMapping("/my-vehicles-by-tenant")
//    @PreAuthorize("hasRole('DEALER')")
//    public ResponseEntity<List<Vehicle>> getCurrentDealerVehiclesByTenant() {
//        List<Vehicle> vehicles = vehicleService.getCurrentDealerVehiclesByTenant();
//        return ResponseEntity.ok(vehicles);
//    }
//
////    todo
////    @PostMapping
////    @PreAuthorize("hasRole('DEALER')")
////    public ResponseEntity<Vehicle> createVehicle(@RequestBody Vehicle vehicle) {
////        Vehicle createdVehicle = vehicleService.createVehicle(vehicle);
////        return ResponseEntity.ok(createdVehicle);
////    }
//
//    @DeleteMapping("/{vehicleId}")
//    @PreAuthorize("hasRole('DEALER')")
//    public ResponseEntity<Void> deleteVehicle(@PathVariable UUID vehicleId) {
//        vehicleService.deleteVehicle(vehicleId);
//        return ResponseEntity.noContent().build();
//    }
//}
