package com.taxbridge.qmessenger.service;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class WhatsAppService {

    public Map<String, Object> sendWhatsApp(String phone, String text) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", "success");
        result.put("message", "WhatsApp message sent (mock)");
        result.put("to", phone);
        result.put("body", text);
        return result;
    }
}
