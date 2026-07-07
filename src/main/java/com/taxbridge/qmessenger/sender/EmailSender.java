package com.taxbridge.qmessenger.sender;

import com.taxbridge.qmessenger.entity.Message;

public interface EmailSender {

    /**
     * Send email using explicit parameters.
     */
    boolean sendEmail(String toEmail, String subject, String body);

    /**
     * Send email using Message entity.
     */
    default boolean sendEmail(Message msg) {
        return sendEmail(msg.getEmail(), msg.getSubject(), msg.getMessageBody());
    }
}
