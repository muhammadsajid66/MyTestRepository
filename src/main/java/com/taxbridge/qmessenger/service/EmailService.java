package com.taxbridge.qmessenger.service;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public Map<String, Object> sendEmail(String to, String subject, String body) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", "success");
        result.put("message", "Email sent (mock)");
        result.put("to", to);
        result.put("subject", subject);
        return result;
    }
}
