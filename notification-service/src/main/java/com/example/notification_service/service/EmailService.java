package com.example.notification_service.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendUserCreateMessage(String mail) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.");
        message.setFrom(mail);
        mailSender.send(message);
    }

    public void sendDeleteMessage(String mail) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("Здравствуйте! Ваш аккаунт был удалён.");
        message.setFrom(mail);
        mailSender.send(message);
    }
}
