package com.talibansari0104.inventory.repository;

import com.talibansari0104.inventory.entity.Dealer;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DealerRepository extends JpaRepository<Dealer, UUID> {
    boolean existsByEmail(@Email @NotBlank String email);
    Optional<Dealer> findByIdAndTenantId(UUID id, String tenantId);

    Page<Dealer> findAllByTenantId(String tenantId, Pageable pageable);

    @Query("""
    SELECT d.subscriptionType, COUNT(d)
    FROM Dealer d
    GROUP BY d.subscriptionType
    """)
    List<Object[]> countBySubscription();
}
