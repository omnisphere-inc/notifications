package com.omnisphere.notifications.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.notifications.client.FrontendapiClient;
@RestController
@RequestMapping("/v2")
public class NotificationsController {
    private final FrontendapiClient frontendapiClient;
    public NotificationsController(String unusedParam, FrontendapiClient frontendapiClient) {
        this.frontendapiClient = frontendapiClient;
    }

    @GetMapping("/{id}")
    public String getNotifications(String unusedParam, @PathVariable String id) {
        String frontendapiData = frontendapiClient.fetchFrontendapi(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
