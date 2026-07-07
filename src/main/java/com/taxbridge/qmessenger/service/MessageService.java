package com.taxbridge.qmessenger.service;

import com.taxbridge.qmessenger.entity.Message;
import com.taxbridge.qmessenger.repository.MessageRepository;
import com.taxbridge.qmessenger.sender.EmailSender;
import com.taxbridge.qmessenger.sender.SmsSender;
import com.taxbridge.qmessenger.sender.WhatsAppSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private EmailSender emailSender;

    @Autowired
    private SmsSender smsSender;

    @Autowired
    private WhatsAppSender whatsAppSender;

    // ---------------- Fetch Pending Messages ----------------

    public List<Message> getPendingEmails() {
        return messageRepository.findByStatusCodeAndTypeCode((short) 1, (short) 2);
    }

    public List<Message> getPendingSms() {
        return messageRepository.findByStatusCodeAndTypeCode((short) 1, (short) 1);
    }

    public List<Message> getPendingWhatsApp() {
        return messageRepository.findByStatusCodeAndTypeCode((short) 1, (short) 3);
    }

    public List<Message> getPendingAlerts() {
        return messageRepository.findByStatusCodeAndTypeCode((short) 1, (short) 4);
    }

    // ---------------- Send Email ----------------

    public void sendEmail(Message msg) {
        if (msg.getEmail() == null || msg.getEmail().isEmpty()) {
            logFailed(msg, "EMAIL", "Email address is empty");
            return;
        }

        msg.setChannel("EMAIL");

        try {
            emailSender.sendEmail(msg);
            markDelivered(msg);
            logSuccess(msg, "EMAIL");
        } catch (Exception ex) {
            logFailed(msg, "EMAIL", ex.getMessage());
        }
    }

    // ---------------- Send SMS ----------------

    public void sendSms(Message msg) {
        if (msg.getSms() == null || msg.getSms().isEmpty()) {
            logFailed(msg, "SMS", "SMS number is empty");
            return;
        }

        msg.setChannel("SMS");

        try {
            smsSender.sendSms(msg);
            markDelivered(msg);
            logSuccess(msg, "SMS");
        } catch (Exception ex) {
            logFailed(msg, "SMS", ex.getMessage());
        }
    }

    // ---------------- Send WhatsApp ----------------

    public void sendWhatsApp(Message msg) {
        if (msg.getWhatsapp() == null || msg.getWhatsapp().isEmpty()) {
            logFailed(msg, "WHATSAPP", "WhatsApp number is empty");
            return;
        }

        msg.setChannel("WHATSAPP");

        try {
            whatsAppSender.sendWhatsApp(msg);
            markDelivered(msg);
            logSuccess(msg, "WHATSAPP");
        } catch (Exception ex) {
            logFailed(msg, "WHATSAPP", ex.getMessage());
        }
    }

    // ---------------- Save Message ----------------

    public void saveMessage(Message msg) {
        msg.setStatusCode((short) 1); // pending
        msg.setCreatedAt(LocalDateTime.now());
        messageRepository.save(msg);
    }

    // ---------------- Helper Methods ----------------

    private void markDelivered(Message msg) {
        msg.setDeliveredAt(LocalDateTime.now());
        msg.setStatusCode((short) 2); // delivered
        messageRepository.save(msg);
    }

    private void logSuccess(Message msg, String channel) {
        System.out.println(String.format(
                "✅ %s sent successfully | To: %s | Subject: %s | Body: %s",
                channel,
                getRecipient(msg, channel),
                msg.getSubject(),
                msg.getMessageBody()
        ));
    }

    private void logFailed(Message msg, String channel, String reason) {
        System.out.println(String.format(
                "❌ Failed to send %s | To: %s | Subject: %s | Body: %s | Reason: %s",
                channel,
                getRecipient(msg, channel),
                msg.getSubject(),
                msg.getMessageBody(),
                reason
        ));
    }

    private String getRecipient(Message msg, String channel) {
        switch (channel) {
            case "EMAIL":
                return msg.getEmail();
            case "SMS":
                return msg.getSms();
            case "WHATSAPP":
                return msg.getWhatsapp();
            default:
                return "UNKNOWN";
        }
    }
}
