package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Override
    public String send() {
        return "real notification";
    }
}
