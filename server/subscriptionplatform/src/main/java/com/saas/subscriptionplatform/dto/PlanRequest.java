package com.saas.subscriptionplatform.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlanRequest {

    private String name;
    private Double price;
    private Integer durationDays;
}