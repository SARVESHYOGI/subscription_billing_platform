package com.saas.subscriptionplatform.controller;

import com.saas.subscriptionplatform.dto.PaymentRequest;
import com.saas.subscriptionplatform.model.Payment;
import com.saas.subscriptionplatform.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public Payment pay(@RequestBody PaymentRequest request) {
        return paymentService.pay(request);
    }
}
