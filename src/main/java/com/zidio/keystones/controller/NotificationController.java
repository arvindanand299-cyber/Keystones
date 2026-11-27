
package com.zidio.keystones.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zidio.keystones.dto.NotificationDTO;
import com.zidio.keystones.service.NotificationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/send")
    public ResponseEntity<String> sendNotification(
            @RequestBody NotificationDTO notification) {

        notificationService.notification(notification);

        return ResponseEntity.ok("Notification sent successfully");
    }
}
