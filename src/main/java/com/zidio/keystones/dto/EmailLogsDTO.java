package com.zidio.keystones.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailLogsDTO {
    private String recipientMail;
    private String subject;
    private String body;
    private boolean sentStatus;
}
