package com.skillbox.booking_app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    private final ConfigReader configReader;

    public AppConfig(ConfigReader configReader) {
        this.configReader = configReader;
    }

    @Bean
    public Config config() {
        return configReader.read();
    }
}
