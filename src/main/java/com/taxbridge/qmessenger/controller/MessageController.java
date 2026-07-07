package com.taxbridge.qmessenger.controller;

import com.taxbridge.qmessenger.dto.SendRequest;
import com.taxbridge.qmessenger.entity.Message;
import com.taxbridge.qmessenger.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/qm")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @PostMapping("/send")
    public ResponseEntity<String> sendMessage(@RequestBody SendRequest req) {

        // --- Required field checks ---
        if (req.getTypeCode() == null)
            return ResponseEntity.badRequest().body("Error: 'typeCode' is required (1=SMS, 2=Email, 3=WhatsApp, 4=Screen Alert).");

        if (req.getPriorityCode() == null)
            return ResponseEntity.badRequest().body("Error: 'priorityCode' is required.");

        if (req.getSubject() == null || req.getSubject().isBlank())
            return ResponseEntity.badRequest().body("Error: 'subject' cannot be null or empty.");

        if (req.getMessageBody() == null || req.getMessageBody().isBlank())
            return ResponseEntity.badRequest().body("Error: 'messageBody' cannot be null or empty.");

        // --- Type-specific validation ---
        short type = req.getTypeCode();

        if (type == 1 && (req.getSms() == null || req.getSms().isBlank()))
            return ResponseEntity.badRequest().body("Error: 'sms' cannot be null when typeCode=1.");

        if (type == 2 && (req.getEmail() == null || req.getEmail().isBlank()))
            return ResponseEntity.badRequest().body("Error: 'email' cannot be null when typeCode=2.");

        if (type == 3 && (req.getWhatsapp() == null || req.getWhatsapp().isBlank()))
            return ResponseEntity.badRequest().body("Error: 'whatsapp' cannot be null when typeCode=3.");

        // --- Build Message entity ---
        Message msg = new Message();
        msg.setTypeCode(req.getTypeCode());
        msg.setPriorityCode(req.getPriorityCode());
        msg.setSubject(req.getSubject());
        msg.setMessageBody(req.getMessageBody());
        msg.setSms(req.getSms());
        msg.setEmail(req.getEmail());
        msg.setWhatsapp(req.getWhatsapp());
        msg.setCreatedAt(LocalDateTime.now());
        msg.setNextRunDatetime(req.getNextRunDatetime() != null ? req.getNextRunDatetime() : LocalDateTime.now());
        msg.setInstanceId(
                req.getInstanceId() != null
                        ? req.getInstanceId().shortValue()
                        : (short) 1
        );

        msg.setStatusCode((short) 1); // always 'ready for delivery'

        messageService.saveMessage(msg);

        return ResponseEntity.ok("Message has been queued for delivery.");
    }
}
