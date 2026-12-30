package com.chaicode.hello_spring_boot;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("whatsapp")
public class WhatsAppService implements NotificationService {
    @Override
    public void send(String title) {
        System.out.println("Sending WhatApp notification");
        System.out.println(title);
    }
}
