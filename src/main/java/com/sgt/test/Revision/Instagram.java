package com.sgt.test.Revision;

import org.springframework.stereotype.Component;
@Component
public class Instagram implements Message{
    @Override
    public void send() {
        System.out.println("Instagram is sending a message...");
    }
}

