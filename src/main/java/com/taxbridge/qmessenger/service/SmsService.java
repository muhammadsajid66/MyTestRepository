package com.taxbridge.qmessenger.service;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class SmsService {

    public Map<String, Object> sendSms(String phone, String text) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", "success");
        result.put("message", "SMS sent (mock)");
        result.put("to", phone);
        result.put("body", text);
        return result;
    }
}
