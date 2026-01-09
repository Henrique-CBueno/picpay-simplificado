package com.henrique.picpay_simplificado.notification;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.henrique.picpay_simplificado.transaction.Transaction;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationProducer notificationProducer;

    public NotificationService(NotificationProducer notificationProducer) {
        this.notificationProducer = notificationProducer;
    }


    public void notify(Transaction transaction) throws JsonProcessingException {
        notificationProducer.sendNotification(transaction);
    }
}
