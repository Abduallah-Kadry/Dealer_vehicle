package com.app.dealer_vehicle.service;

import com.app.dealer_vehicle.config.SecurityConfig.CurrentUserResolver;
import com.app.dealer_vehicle.dto.DealerWithUserDTO;
import com.app.dealer_vehicle.mapper.DealerMapper;
import com.app.dealer_vehicle.entity.User;
import com.app.dealer_vehicle.entity.DealerProfile;
import com.app.dealer_vehicle.repository.DealerRepository;
import com.app.dealer_vehicle.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Slf4j
@RequiredArgsConstructor
@Service
public class DealerService {

    private final DealerRepository dealerRepository;
    private final UserRepository userRepository;
    private final DealerMapper dealerMapper;
    private final CurrentUserResolver currentUserResolver;

    @Transactional(readOnly = true)
    public Page<DealerWithUserDTO> readDealersWithUserDetails(Pageable pageable) {
        Page<User> usersWithDealers = userRepository.findAllUsersWithDealerProfiles(pageable);
        return usersWithDealers.map(dealerMapper::toDealerWithUserDTO);
    }

    @Transactional(readOnly = true)
    public Optional<User> getUserByDealerId(Long dealerId) {
        return userRepository.findByDealerProfileId(dealerId);
    }
//
//    @Transactional(readOnly = true)
//    public Optional<DealerProfile> getDealerById(Long id) {
//        return dealerRepository.findById(id);
//    }
//
//    @Transactional(readOnly = true)
//    public Optional<DealerProfile> getDealerByUserId(UUID userId) {
//        return dealerRepository.findByUserId(userId);
//    }
//
//    @Transactional(readOnly = true)
//    public Page<DealerProfile> getDealersBySubscriptionType(SubscriptionType subscriptionType, Pageable pageable) {
//        return dealerRepository.findAllBySubscriptionType(subscriptionType, pageable);
//    }
//
//    @Transactional(readOnly = true)
//    public Page<DealerProfile> getDealersByTenantId(UUID tenantId, Pageable pageable) {
//        return dealerRepository.findAllByTenantId(tenantId, pageable);
//    }
//
//    @Transactional
//    public DealerProfile createDealerProfile(DealerProfile dealerProfile) {
//        UUID currentUserId = currentUserResolver.getCurrentUserId();
//        dealerProfile.setTenant_id(UUID.randomUUID());
//
//        if (dealerRepository.existsByUserIdAndTenantId(currentUserId, dealerProfile.getTenant_id())) {
//            throw new IllegalStateException("Dealer profile already exists for this user and tenant");
//        }
//
//        DealerProfile savedProfile = dealerRepository.save(dealerProfile);
//        log.info("Created dealer profile with id: {} for user: {}", savedProfile.getId(), currentUserId);
//        return savedProfile;
//    }
//
//    @Transactional
//    public DealerProfile updateDealerProfile(Long id, DealerProfile dealerProfile) {
//        return dealerRepository.findById(id)
//                .map(existingProfile -> {
//                    if (dealerProfile.getSubscriptionType() != null) {
//                        existingProfile.setSubscriptionType(dealerProfile.getSubscriptionType());
//                    }
//                    if (dealerProfile.getTenant_id() != null) {
//                        existingProfile.setTenant_id(dealerProfile.getTenant_id());
//                    }
//                    DealerProfile updatedProfile = dealerRepository.save(existingProfile);
//                    log.info("Updated dealer profile with id: {}", updatedProfile.getId());
//                    return updatedProfile;
//                })
//                .orElseThrow(() -> new IllegalArgumentException("Dealer profile not found with id: " + id));
//    }
//
//    @Transactional
//    public void deleteDealerProfile(Long id) {
//        if (dealerRepository.existsById(id)) {
//            dealerRepository.deleteById(id);
//            log.info("Deleted dealer profile with id: {}", id);
//        } else {
//            throw new IllegalArgumentException("Dealer profile not found with id: " + id);
//        }
//    }
//
//    @Transactional(readOnly = true)
//    public List<Object[]> getDealerStatisticsBySubscription() {
//        return dealerRepository.countGroupedBySubscriptionType();
//    }
//
//    @Transactional(readOnly = true)
//    public boolean dealerExists(UUID userId, UUID tenantId) {
//        return dealerRepository.existsByUserIdAndTenantId(userId, tenantId);
//    }


}
