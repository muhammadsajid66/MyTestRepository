package com.taxbridge.qmessenger.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages", schema = "qm")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "message_id")
    private Long messageId;

    @Column(name = "priority_code", nullable = false)
    private Short priorityCode;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "sms", length = 20)
    private String sms;

    @Column(name = "whatsapp", length = 20)
    private String whatsapp;

    @Column(name = "subject", length = 150, nullable = false)
    private String subject;

    @Column(name = "message_body", nullable = false, columnDefinition = "text")
    private String messageBody;

    @Column(name = "instance_id")
    private Short instanceId;

    @Column(name = "sms_gateway")
    private Short smsGateway;

    @Column(name = "next_run_datetime")
    private LocalDateTime nextRunDatetime;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "delivered_at")
    private LocalDateTime deliveredAt;

    @Column(name = "status_code")
    private Short statusCode;

    @Column(name = "type_code")
    private Short typeCode;

    @Transient
    private String channel; // used dynamically for sending

    // ---------------- Getters and Setters ----------------

    public Long getMessageId() {
        return messageId;
    }

    public void setMessageId(Long messageId) {
        this.messageId = messageId;
    }

    public Short getPriorityCode() {
        return priorityCode;
    }

    public void setPriorityCode(Short priorityCode) {
        this.priorityCode = priorityCode;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSms() {
        return sms;
    }

    public void setSms(String sms) {
        this.sms = sms;
    }

    public String getWhatsapp() {
        return whatsapp;
    }

    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessageBody() {
        return messageBody;
    }

    public void setMessageBody(String messageBody) {
        this.messageBody = messageBody;
    }

    public Short getInstanceId() {
        return instanceId;
    }

    public void setInstanceId(Short instanceId) {
        this.instanceId = instanceId;
    }

    public Short getSmsGateway() {
        return smsGateway;
    }

    public void setSmsGateway(Short smsGateway) {
        this.smsGateway = smsGateway;
    }

    public LocalDateTime getNextRunDatetime() {
        return nextRunDatetime;
    }

    public void setNextRunDatetime(LocalDateTime nextRunDatetime) {
        this.nextRunDatetime = nextRunDatetime;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(LocalDateTime deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    public Short getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Short statusCode) {
        this.statusCode = statusCode;
    }

    public Short getTypeCode() {
        return typeCode;
    }

    public void setTypeCode(Short typeCode) {
        this.typeCode = typeCode;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }
}
