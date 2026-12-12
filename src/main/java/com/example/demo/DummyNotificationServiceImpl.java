package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class DummyNotificationServiceImpl implements NotificationService{

    @Override
    public String send() {
        return "dummy notification";
    }
}
