package com.taxbridge.qmessenger.service;

import org.springframework.stereotype.Service;

@Service
public class MessageSender {

    // Stub methods — return true to simulate success
    public boolean sendEmail(String to, String subject, String body) {
        System.out.println("Simulated Email sent to " + to + " | Subject: " + subject);
        return true;
    }

    public boolean sendSms(String to, String body) {
        System.out.println("Simulated SMS sent to " + to + " | Message: " + body);
        return true;
    }

    public boolean sendWhatsapp(String to, String body) {
        System.out.println("Simulated WhatsApp message sent to " + to + " | Message: " + body);
        return true;
    }

    public boolean sendInApp(String to, String body) {
        System.out.println("Simulated In-App message sent to " + to + " | Message: " + body);
        return true;
    }
}
