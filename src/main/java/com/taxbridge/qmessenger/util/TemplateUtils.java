package com.taxbridge.qmessenger.util;
import java.util.Map;
public class TemplateUtils {
    public static String applyParams(String template, Map<String,String> params) {
        if (template == null) return null;
        if (params == null || params.isEmpty()) return template;
        String out = template;
        for (Map.Entry<String,String> e : params.entrySet()) {
            out = out.replace("{{" + e.getKey() + "}}", e.getValue());
        }
        return out;
    }
}
