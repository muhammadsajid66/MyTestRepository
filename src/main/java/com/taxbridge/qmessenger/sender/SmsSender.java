package com.taxbridge.qmessenger.sender;

import com.taxbridge.qmessenger.entity.Message;
import org.springframework.stereotype.Component;

@Component
public class SmsSender {

    public void sendSms(Message msg) {
      //  System.out.println("Sending SMS to: " + msg.getSms());
      //  System.out.println("Message: " + msg.getMessageBody());
    }
}
