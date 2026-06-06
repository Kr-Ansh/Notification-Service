package com.irons.notificationservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumerService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationConsumerService.class);

    @KafkaListener(topics = "library-transactions", groupId = "library-notification-group")
    public void listenToLibraryTransactions(String message) {
        logger.info("[NOTIFICATION-SERVICE] Processing Live Event Alert: {}", message);

        // 💡 In production, this is where we would hook up JavaMailSender
        // or a Twilio SMS API to fire real alerts to the user!
        logger.info("📩 Simulated Email/SMS notification sent successfully to the patron context.");
    }
}
