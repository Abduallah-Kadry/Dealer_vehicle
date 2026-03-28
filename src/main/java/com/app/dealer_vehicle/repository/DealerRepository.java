package com.app.dealer_vehicle.repository;

import com.app.dealer_vehicle.entity.DealerProfile;
import com.app.dealer_vehicle.enums.SubscriptionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface DealerRepository extends JpaRepository<DealerProfile, Long> {


    Page<DealerProfile> findAll(Pageable pageable);
//
//    Page<DealerProfile> findAllBySubscriptionType(SubscriptionType subscriptionType, Pageable pageable);
//
//    Page<DealerProfile> findAllByTenantId(UUID tenantId, Pageable pageable);
//
//    @Query("""
//            SELECT d.subscriptionType, COUNT(d)
//            FROM DealerProfile d
//            GROUP BY d.subscriptionType
//            """)
//    java.util.List<Object[]> countGroupedBySubscriptionType();
//
//    boolean existsByUserIdAndTenantId(UUID userId, UUID tenantId);

//
//    @Query("SELECT d FROM DealerProfile d WHERE d.userId = :userId")
//    Optional<DealerProfile> findByUserIdUnchecked(@Param("userId") UUID userId);

}
