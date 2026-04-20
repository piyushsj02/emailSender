package com.psj.emailsender;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    JavaMailSender mailSender;
    public String sendEmail(String to, String subject, String text) {
       try{
           SimpleMailMessage mail = new SimpleMailMessage();
           mail.setTo(to);
           mail.setSubject(subject);
           mail.setText(text);

           mailSender.send(mail);
           return "Email Sent";

       }
       catch (MailException e) {
           return "Email Failed";
       }


    }
}
