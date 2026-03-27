package com.app.dealer_vehicle.repository;

import com.app.dealer_vehicle.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u LEFT JOIN FETCH u.dealerProfile LEFT JOIN FETCH u.adminProfile WHERE u.email = :email")
    Optional<User> findByEmail(String email);

    @Query("SELECT COUNT(s) from User s JOIN s.roles a where a.role  = 'ROLE_ADMIN' ")
    long countAdminUser();
}
