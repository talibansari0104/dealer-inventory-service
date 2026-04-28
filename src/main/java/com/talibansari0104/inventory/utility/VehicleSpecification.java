package com.talibansari0104.inventory.utility;


import com.talibansari0104.inventory.entity.Dealer;
import com.talibansari0104.inventory.entity.SubscriptionType;
import com.talibansari0104.inventory.entity.Vehicle;
import com.talibansari0104.inventory.entity.Status;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class VehicleSpecification {

    public static Specification<Vehicle> filter(
            String tenantId,
            String model,
            Status status,
            BigDecimal priceMin,
            BigDecimal priceMax,
            SubscriptionType subscription
    ) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            // tenant filter (mandatory)
            predicates.add(cb.equal(root.get("tenantId"), tenantId));

            if (model != null && !model.isBlank()) {
                predicates.add(cb.like(
                        cb.lower(root.get("model")),
                        "%" + model.toLowerCase() + "%"
                ));
            }

            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }

            if (priceMin != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), priceMin));
            }

            if (priceMax != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), priceMax));
            }

            // 🔥 NEW: subscription filter (JOIN)
            if (subscription != null) {
                Join<Vehicle, Dealer> dealerJoin = root.join("dealer");
                predicates.add(cb.equal(
                        dealerJoin.get("subscriptionType"),
                        subscription
                ));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
