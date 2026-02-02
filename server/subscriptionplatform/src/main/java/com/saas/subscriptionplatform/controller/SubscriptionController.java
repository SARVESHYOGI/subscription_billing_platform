package com.saas.subscriptionplatform.controller;

import com.saas.subscriptionplatform.dto.SubscribeRequest;
import com.saas.subscriptionplatform.model.Subscription;
import com.saas.subscriptionplatform.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping
    public Subscription subscribe(@RequestBody SubscribeRequest request) {
        return subscriptionService.subscribe(request);
    }

    @GetMapping("/user/{userId}")
    public List<Subscription> getUserSubscriptions(@PathVariable UUID userId) {
        return subscriptionService.getUserSubscriptions(userId);
    }
}
