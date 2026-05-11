package com.Synergy.synergy.repository;

import com.Synergy.synergy.entity.Customer;
import com.Synergy.synergy.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);

    Page<Customer> findByUserAndIsActiveTrue(
            User user,
            Pageable pageable
    );

    Long countByUserAndIsActiveTrue(User user);

    Page<Customer> findByUserAndIsActiveTrueAndFirstNameContainingIgnoreCaseOrUserAndIsActiveTrueAndEmailContainingIgnoreCase(
            User user1,
            String firstName,
            User user2,
            String email,
            Pageable pageable
    );
}