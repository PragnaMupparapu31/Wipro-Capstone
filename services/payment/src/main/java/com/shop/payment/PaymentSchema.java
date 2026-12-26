package com.shop.payment;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class PaymentSchema {
    @Bean
    ApplicationRunner widenPaymentDocument(JdbcTemplate jdbc) {
        return args -> jdbc.execute("ALTER TABLE payment_records MODIFY COLUMN document LONGTEXT NOT NULL");
    }
}
