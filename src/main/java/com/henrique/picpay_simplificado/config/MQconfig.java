package com.henrique.picpay_simplificado.config;

import com.rabbitmq.client.AMQP;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.Queue;

@Configuration
public class MQconfig {

    @Value("${mq.queues.notification}")
    private String notificationQueue;

    @Bean
    public Queue queueNotificationQueue() {
        return new Queue(notificationQueue, true);
    }
}
