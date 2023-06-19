package com.gpse.basis.web;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

/**
 * Service für den SMTP Server.
 */
@Service
public class EmailSenderService {
    @Autowired
    private JavaMailSender javaMailSender;

    /**
     * Sendet eine Mail an den gewünschten User.
     * @param from
     * @param to
     * @param subject
     * @param text
     * @throws MessagingException
     */
    void sendEmail(String from, String to, String subject, String text) throws MessagingException {
        MimeMessage msg = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(msg, true);

        helper.setFrom(from);
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(text, true);
        javaMailSender.send(msg);

    }
}
