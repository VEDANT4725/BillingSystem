package com.indore.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender sender;

    public void sendBill(String toEmail, byte[] pdf) throws MailException, MessagingException {
        try {
            MimeMessage message = sender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message);
            helper.setTo(toEmail);
            helper.setSubject("Restaurant Bill");
            helper.setText("Thank you for visiting. Please find your bill attached");
            helper.addAttachment("bill.pdf", new ByteArrayResource(pdf));
            sender.send(message);
        } catch (Exception e) {
            System.err.println("Email sending Failed"+ e.getMessage());
            throw new RuntimeException("email service Temp unavailable.");
        }
    }



}
