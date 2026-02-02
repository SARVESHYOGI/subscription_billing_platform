package com.saas.subscriptionplatform.repository;

import com.saas.subscriptionplatform.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {
}
