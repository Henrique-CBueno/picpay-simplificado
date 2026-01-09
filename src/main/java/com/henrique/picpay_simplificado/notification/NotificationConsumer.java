package com.henrique.picpay_simplificado.notification;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.henrique.picpay_simplificado.auth.AuthorizerService;
import com.henrique.picpay_simplificado.transaction.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class NotificationConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(NotificationConsumer.class);
    private final Queue notificationQueue;

    private final ObjectMapper objectMapper;
    private final RestClient restClient;

    public NotificationConsumer(Queue notificationQueue, ObjectMapper objectMapper, RestClient.Builder builder) {
        this.notificationQueue = notificationQueue;
        this.objectMapper = objectMapper;
        this.restClient = builder
                .baseUrl("https://util.devi.tools/api/v1/notify")
                .build();
    }

    @RabbitListener(queues = "${mq.queues.notification}")
    public void recieveNotification(@Payload String payload) throws JsonProcessingException {

        Transaction transaction = objectMapper.readValue(payload, Transaction.class);

        LOGGER.info("✅ MENSAGEM RECEBIDA DO RABBITMQ: {}", transaction);

         ResponseEntity<Notification> response = restClient.post()
         .retrieve()
         .toEntity(Notification.class);

         if (response.getStatusCode().isError()) {
            throw new NotificationExeption("Error sending notification");
         }

        LOGGER.info("✅ NOTIFICACAO ENVIADA");
    }

}
