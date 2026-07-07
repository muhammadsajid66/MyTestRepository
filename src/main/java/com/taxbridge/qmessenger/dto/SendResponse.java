package com.taxbridge.qmessenger.dto;

public class SendResponse {
    public Long messageId;
    public String status;

    public SendResponse(Long messageId, String status) {
        this.messageId = messageId;
        this.status = status;
    }
}
