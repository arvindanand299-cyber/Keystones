
package com.zidio.keystones.service;

import java.time.LocalDateTime;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.zidio.keystones.dto.EmailLogsDTO;
import com.zidio.keystones.dto.NotificationDTO;
import com.zidio.keystones.entity.Notification;
import com.zidio.keystones.repository.NotificationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepo;
    private final EmailService emailService;

    public void notification(NotificationDTO notifications) {

        Set<String> recipientEmails = notifications.getRecepientEmail();

        if (recipientEmails == null || recipientEmails.isEmpty()) {
            throw new RuntimeException("Recipient email is required");
        }

        for (String email : recipientEmails) {

            EmailLogsDTO emailDTO = new EmailLogsDTO();

            emailDTO.setRecipientMail(email);
            emailDTO.setSubject(notifications.getSubject());
            emailDTO.setBody(notifications.getMessage());

            emailService.notify(emailDTO);

            Notification notify = new Notification();

            notify.setRecepientientEmail(email);
            notify.setSubject(notifications.getSubject());
            notify.setMessage(notifications.getMessage());
            notify.setEventType(notifications.getEventType());
            notify.setSentAt(LocalDateTime.now());

            notificationRepo.save(notify);
        }
    }
}
