package service.impl;

import service.NotificationService;

public class EmailNotification implements NotificationService {

    @Override
    public void sendNotification(String message, String recipient) {
        // Проверка адреса: должен содержать '@' и '.'
        if (recipient == null || !recipient.contains("@") || !recipient.contains(".")) {
            System.out.println("[Предупреждение] Некорректный email: " + recipient);
            return;
        }
        System.out.println("[EMAIL] На адрес " + recipient + " отправлено письмо: " + message);
    }
}
