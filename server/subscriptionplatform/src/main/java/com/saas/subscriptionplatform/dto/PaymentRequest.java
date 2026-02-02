package com.saas.subscriptionplatform.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class PaymentRequest {

    private UUID subscriptionId;
    private Double amount;
}
