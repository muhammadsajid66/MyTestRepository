package com.taxbridge.qmessenger.dto;

import java.time.LocalDateTime;

public class SendRequest {

    // Required fields
    private Short typeCode;        // 1=SMS, 2=Email, 3=WhatsApp, 4=Screen Alert
    private Short priorityCode;    // default 1 if not provided
    private String subject;        // required
    private String messageBody;    // required

    // Channel-specific recipients
    private String sms;            // used when typeCode=1
    private String email;          // used when typeCode=2
    private String whatsapp;       // used when typeCode=3

    // Optional
    private LocalDateTime nextRunDatetime; // optional schedule
    private Integer instanceId;            // default 1 if null

    // Getters and setters
    public Short getTypeCode() { return typeCode; }
    public void setTypeCode(Short typeCode) { this.typeCode = typeCode; }

    public Short getPriorityCode() { return priorityCode; }
    public void setPriorityCode(Short priorityCode) { this.priorityCode = priorityCode; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getMessageBody() { return messageBody; }
    public void setMessageBody(String messageBody) { this.messageBody = messageBody; }

    public String getSms() { return sms; }
    public void setSms(String sms) { this.sms = sms; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getWhatsapp() { return whatsapp; }
    public void setWhatsapp(String whatsapp) { this.whatsapp = whatsapp; }

    public LocalDateTime getNextRunDatetime() { return nextRunDatetime; }
    public void setNextRunDatetime(LocalDateTime nextRunDatetime) { this.nextRunDatetime = nextRunDatetime; }

    public Integer getInstanceId() { return instanceId; }
    public void setInstanceId(Integer instanceId) { this.instanceId = instanceId; }
}
