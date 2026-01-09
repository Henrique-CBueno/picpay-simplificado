package com.henrique.picpay_simplificado.notification;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.henrique.picpay_simplificado.transaction.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationProducer {
    private final RabbitTemplate rabbitTemplate;
    private final Queue notificationQueue;
    private static final Logger LOGGER = LoggerFactory.getLogger(NotificationProducer.class);

    public NotificationProducer(RabbitTemplate rabbitTemplate, Queue notificationQueue) {
        this.rabbitTemplate = rabbitTemplate;
        this.notificationQueue = notificationQueue;
    }


    public void sendNotification(Transaction transaction) throws JsonProcessingException {
        LOGGER.info("enviando notificacao para a fila: {}", transaction);

        String json = converteIntoJson(transaction);
        rabbitTemplate.convertAndSend(notificationQueue.getName(), json);
    }




    private String converteIntoJson(Transaction transaction) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.writeValueAsString(transaction);
    }
}
