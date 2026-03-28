package com.app.dealer_vehicle.controller;

import com.app.dealer_vehicle.dto.DealerWithUserDTO;
import com.app.dealer_vehicle.entity.DealerProfile;
import com.app.dealer_vehicle.response.ApiResponse;
import com.app.dealer_vehicle.service.DealerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/dealers")
public class DealerController {

    private final DealerService dealerService;

//    @GetMapping("/all")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<ApiResponse<Page<DealerProfile>>> getAllDealers(
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size,
//            @RequestParam(defaultValue = "id") String sortBy,
//            @RequestParam(defaultValue = "asc") String sortDir) {
//
//        Sort sort = sortDir.equalsIgnoreCase("desc") ?
//                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
//        Pageable pageable = PageRequest.of(page, size, sort);
//
//        Page<DealerProfile> dealers = dealerService.readDealersFromDP(pageable);
//        return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK, "Dealers retrieved successfully", dealers));
//    }

    @GetMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Page<DealerWithUserDTO>>> getAllDealersWithProfile(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<DealerWithUserDTO> dealers = dealerService.readDealersWithUserDetails(pageable);
        return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK, "Dealers retrieved successfully", dealers));
    }


    @GetMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN') or @dealerService.getDealerById(#id).get().tenantId == authentication.details.tenantId")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DealerProfile> getDealerById(@PathVariable Long id) {
        Optional<DealerProfile> dealer = dealerService.getDealerById(id);
        return dealer.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
//
//    @GetMapping("/user/{userId}")
//    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.details.userId")
//    public ResponseEntity<DealerProfile> getDealerByUserId(@PathVariable UUID userId) {
//        Optional<DealerProfile> dealer = dealerService.getDealerByUserId(userId);
//        return dealer.map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    @GetMapping("/subscription/{subscriptionType}")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<Page<DealerProfile>> getDealersBySubscriptionType(
//            @PathVariable SubscriptionType subscriptionType,
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size) {
//
//        Pageable pageable = PageRequest.of(page, size);
//        Page<DealerProfile> dealers = dealerService.getDealersBySubscriptionType(subscriptionType, pageable);
//        return ResponseEntity.ok(dealers);
//    }
//
//    @GetMapping("/tenant/{tenantId}")
//    @PreAuthorize("hasRole('ADMIN') or #tenantId == authentication.details.tenantId")
//    public ResponseEntity<Page<DealerProfile>> getDealersByTenantId(
//            @PathVariable UUID tenantId,
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size) {
//
//        Pageable pageable = PageRequest.of(page, size);
//        Page<DealerProfile> dealers = dealerService.getDealersByTenantId(tenantId, pageable);
//        return ResponseEntity.ok(dealers);
//    }
//
//    @PostMapping
//    @PreAuthorize("hasRole('USER')")
//    public ResponseEntity<DealerProfile> createDealerProfile(@RequestBody DealerProfile dealerProfile) {
//        try {
//            DealerProfile createdDealer = dealerService.createDealerProfile(dealerProfile);
//            return ResponseEntity.ok(createdDealer);
//        } catch (IllegalStateException e) {
//            return ResponseEntity.badRequest().build();
//        }
//    }
//
//    @PutMapping("/{id}")
////    @PreAuthorize("hasRole('ADMIN') or @dealerService.getDealerById(#id).get().tenantId == authentication.details.tenantId")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<DealerProfile> updateDealerProfile(
//            @PathVariable Long id,
//            @RequestBody DealerProfile dealerProfile) {
//        try {
//            DealerProfile updatedDealer = dealerService.updateDealerProfile(id, dealerProfile);
//            return ResponseEntity.ok(updatedDealer);
//        } catch (IllegalArgumentException e) {
//            return ResponseEntity.notFound().build();
//        }
//    }
//
//    @DeleteMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<Void> deleteDealerProfile(@PathVariable Long id) {
//        try {
//            dealerService.deleteDealerProfile(id);
//            return ResponseEntity.noContent().build();
//        } catch (IllegalArgumentException e) {
//            return ResponseEntity.notFound().build();
//        }
//    }
//
//    @GetMapping("/statistics")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<List<Object[]>> getDealerStatistics() {
//        List<Object[]> statistics = dealerService.getDealerStatisticsBySubscription();
//        return ResponseEntity.ok(statistics);
//    }
//
//    @GetMapping("/exists")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<Boolean> checkDealerExists(
//            @RequestParam UUID userId,
//            @RequestParam UUID tenantId) {
//        boolean exists = dealerService.dealerExists(userId, tenantId);
//        return ResponseEntity.ok(exists);
//    }
}