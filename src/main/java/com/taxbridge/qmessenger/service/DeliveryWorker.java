package com.taxbridge.qmessenger.service;

import com.taxbridge.qmessenger.entity.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DeliveryWorker {

    @Autowired
    private MessageService messageService;

    // Run every 10 seconds (or adjust as needed)
    @Scheduled(fixedDelayString = "${qm.worker.poll-interval-seconds:10}000")
    public void processMessages() {

        // ----------------- EMAIL -----------------
        for (Message msg : messageService.getPendingEmails()) {
            try {
                messageService.sendEmail(msg);
            } catch (Exception ex) {
                System.err.println("❌ Failed to send EMAIL for message ID: " + msg.getMessageId() + " | " + ex.getMessage());
            }
        }

        // ----------------- SMS -----------------
        for (Message msg : messageService.getPendingSms()) {
            try {
                messageService.sendSms(msg);
            } catch (Exception ex) {
                System.err.println("❌ Failed to send SMS for message ID: " + msg.getMessageId() + " | " + ex.getMessage());
            }
        }

        // ----------------- WHATSAPP -----------------
        for (Message msg : messageService.getPendingWhatsApp()) {
            try {
                messageService.sendWhatsApp(msg);
            } catch (Exception ex) {
                System.err.println("❌ Failed to send WHATSAPP for message ID: " + msg.getMessageId() + " | " + ex.getMessage());
            }
        }

        // ----------------- ALERTS -----------------
        for (Message msg : messageService.getPendingAlerts()) {
            try {
                // Implement alert sending if you have an AlertSender
                // messageService.sendAlert(msg);
                System.out.println("⚠️ Alert pending for message ID: " + msg.getMessageId());
            } catch (Exception ex) {
                System.err.println("❌ Failed to process ALERT for message ID: " + msg.getMessageId() + " | " + ex.getMessage());
            }
        }
    }
}
