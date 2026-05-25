package com.ShekharFirstProj.ShekharP1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean // Define Bean ,Then Create a constructor of that class

    public PaymentBean paymentBean()
    {
        // More Logic can come
        return new PaymentBean(); // Here as a developer i am deciding how this bean should be created
    }
}
