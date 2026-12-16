
package org.sky.service.service;

public class EmailNotification implements NotificationService {

    @Override
    public void sendNotification(String recipient, String message) {
        System.out.println("[Email] To: " + recipient);
        System.out.println("Message: " + message);
    }
}
