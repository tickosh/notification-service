package kz.tickosh.notification.rabbit;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class EventListener {

    @RabbitListener(queues = "notification_queue")
    public void handleEventCreated(EventCreatedMessage message) {
        System.out.println("=============================================");
        System.out.println("ПОЛУЧЕНО НОВОЕ СОБЫТИЕ!");
        System.out.println("ID: " + message.eventId());
        System.out.println("Название: " + message.eventName());
        System.out.println("Начинаю отправку уведомлений...");
        System.out.println("=============================================");
    }
}

record EventCreatedMessage(Long eventId, String eventName) {}
