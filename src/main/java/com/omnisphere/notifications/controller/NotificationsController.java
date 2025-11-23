package com.omnisphere.notifications.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.notifications.client.FrontendapiClient;
@RestController
@RequestMapping("/notifications")
public class NotificationsController {
    private final FrontendapiClient frontendapiClient;
    public NotificationsController(FrontendapiClient frontendapiClient) {
        this.frontendapiClient = frontendapiClient;
    }

    @GetMapping("/{id}")
    public String getNotifications(@PathVariable String id) {
        String frontendapiData = frontendapiClient.fetchFrontendapi(id);        return "notifications data for ID: " + id;
    }
}
