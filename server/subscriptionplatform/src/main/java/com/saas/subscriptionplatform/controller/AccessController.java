package com.saas.subscriptionplatform.controller;

import com.saas.subscriptionplatform.dto.AccessResponse;
import com.saas.subscriptionplatform.service.AccessService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/access")
@RequiredArgsConstructor
public class AccessController {

    private final AccessService accessService;

    @GetMapping("/check/{userId}")
    public AccessResponse checkAccess(@PathVariable UUID userId) {
        return accessService.checkAccess(userId);
    }
}
