package com.saas.subscriptionplatform.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AccessResponse {

    private boolean allowed;
    private String message;
}