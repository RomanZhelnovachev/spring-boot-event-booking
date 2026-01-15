package com.skillbox.booking_app.config;

import org.springframework.stereotype.Component;

@Component
public class ConfigReaderEnvironment implements ConfigReader{
    @Override
    public Config read() {
        String jwtSecret = System.getenv("JWT_SECRET");
        return new Config(jwtSecret);
    }
}