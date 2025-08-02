package com.sgt.test.Revision;

import org.springframework.stereotype.Component;

@Component
public class Whatsapp implements Message{
    @Override
    public void send() {
        System.out.println("Whatsapp is sending a message...");
    }
}
