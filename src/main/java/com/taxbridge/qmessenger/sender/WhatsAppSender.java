package com.taxbridge.qmessenger.sender;

import com.taxbridge.qmessenger.entity.Message;
import org.springframework.stereotype.Component;

@Component
public class WhatsAppSender {

    public void sendWhatsApp(Message msg) {
      //  System.out.println("Sending WhatsApp to: " + msg.getWhatsapp());
      //  System.out.println("Message: " + msg.getMessageBody());
    }
}
