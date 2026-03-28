package com.app.dealer_vehicle.repository;

import com.app.dealer_vehicle.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u LEFT JOIN FETCH u.dealerProfile LEFT JOIN FETCH u.adminProfile WHERE u.email = :email")
    Optional<User> findByEmail(String email);

    @Query("SELECT COUNT(s) from User s JOIN s.roles a where a.role  = 'ROLE_ADMIN' ")
    long countAdminUser();

    @Query("SELECT u FROM User u WHERE u.dealerProfile.id = :dealerProfileId")
    Optional<User> findByDealerProfileId(Long dealerProfileId);

    @Query("SELECT u FROM User u WHERE u.dealerProfile.id = :adminProfileId")
    Optional<User> findByAdminProfileId(Long adminProfileId);

    @Query("SELECT u FROM User u JOIN FETCH u.dealerProfile WHERE u.dealerProfile IS NOT NULL")
    List<User> findAllUsersWithDealerProfiles();

    @Query(value = "SELECT u FROM User u JOIN FETCH u.dealerProfile WHERE u.dealerProfile IS NOT NULL",
           countQuery = "SELECT COUNT(u) FROM User u WHERE u.dealerProfile IS NOT NULL")
    Page<User> findAllUsersWithDealerProfiles(Pageable pageable);
}
