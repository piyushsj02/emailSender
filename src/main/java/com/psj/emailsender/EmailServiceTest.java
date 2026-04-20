package com.psj.emailsender;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceTest {

    @Autowired
    private EmailService emailService;

    public String sendEmail(Email email) {
            return emailService.sendEmail(email.getTo(),email.getSubject(),email.getText());
    }
}
