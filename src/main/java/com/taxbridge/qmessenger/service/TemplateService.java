package com.taxbridge.qmessenger.service;

import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.LinkedHashMap;

@Service
public class TemplateService {

    public List<Map<String, Object>> list() {
        // Placeholder: return example template
        Map<String, Object> template = new LinkedHashMap<>();
        template.put("templateId", 1);
        template.put("subject", "Sample Template");
        template.put("body", "Hello {{name}}, your message is queued.");

        List<Map<String, Object>> templates = new ArrayList<>();
        templates.add(template);

        return templates;
    }
}
