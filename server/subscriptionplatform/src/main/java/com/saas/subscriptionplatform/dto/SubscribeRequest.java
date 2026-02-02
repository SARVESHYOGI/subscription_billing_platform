package com.saas.subscriptionplatform.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class SubscribeRequest {

    private UUID userId;
    private UUID planId;
}