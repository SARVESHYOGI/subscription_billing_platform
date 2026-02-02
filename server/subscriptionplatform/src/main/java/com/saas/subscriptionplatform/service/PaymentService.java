package com.saas.subscriptionplatform.service;

import com.saas.subscriptionplatform.dto.PaymentRequest;
import com.saas.subscriptionplatform.model.Payment;
import com.saas.subscriptionplatform.model.Plan;
import com.saas.subscriptionplatform.model.Subscription;
import com.saas.subscriptionplatform.repository.PaymentRepository;
import com.saas.subscriptionplatform.repository.PlanRepository;
import com.saas.subscriptionplatform.repository.SubscriptionRepository;
import com.saas.subscriptionplatform.util.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final PlanRepository planRepository;
    private final SubscriptionService subscriptionService;

    public Payment pay(PaymentRequest request) {
        UUID tenantId = TenantContext.getTenantId();

        Subscription subscription = subscriptionRepository.findById(request.getSubscriptionId())
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        if (!subscription.getTenantId().equals(tenantId)) {
            throw new RuntimeException("Unauthorized payment attempt");
        }

        // Mock payment gateway
        boolean paymentSuccess = mockPaymentGateway(request.getAmount());

        Payment payment = new Payment();
        payment.setTenantId(tenantId);
        payment.setSubscriptionId(subscription.getId());
        payment.setAmount(request.getAmount());
        payment.setPayerType("USER");
        payment.setStatus(paymentSuccess ? "SUCCESS" : "FAILED");

        Payment savedPayment = paymentRepository.save(payment);

        if (paymentSuccess) {
            Plan plan = planRepository.findById(subscription.getPlanId())
                    .orElseThrow(() -> new RuntimeException("Plan not found"));

            subscriptionService.activateSubscription(
                    subscription.getId(),
                    plan.getDurationDays()
            );
        }

        return savedPayment;
    }

    private boolean mockPaymentGateway(Double amount) {
        // Simple mock: payments above 0 succeed
        return amount != null && amount > 0;
    }
}
