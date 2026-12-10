package com.alwifaq.agency.web.rest;

import com.alwifaq.agency.service.PushSubscriptionService;
import com.alwifaq.agency.service.WebPushService;
import com.alwifaq.agency.service.dto.PushMessageDTO;
import com.alwifaq.agency.service.dto.PushSubscriptionDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/push")
public class PushResource {

    private final PushSubscriptionService service;
    private final WebPushService webPushService;

    public PushResource(PushSubscriptionService service, WebPushService webPushService) {
        this.service = service;
        this.webPushService = webPushService;
    }

    @PostMapping("/subscribe")
    public void subscribe(@RequestBody PushSubscriptionDTO subscription) {
        service.add(subscription);
    }

    @PostMapping("/send")
    public void sendNotification(@RequestBody PushMessageDTO message) {
        webPushService.send(message.getTitle(), message.getBody(), message.getUrl());
    }
}
