package se.sprinto.hakan.demorefactoring.service;

import se.sprinto.hakan.demorefactoring.model.Notification;
import se.sprinto.hakan.demorefactoring.sender.NotificationSender;

import java.util.List;

public class NotificationService {
    private final List<NotificationSender> senders;

    public NotificationService(List<NotificationSender> senders) {
        this.senders = senders;
    }

    public void sendNotification(Notification notification) {
        for (NotificationSender sender : senders) {
            if (sender.supports(notification)) {
                sender.send(notification);
                return;
            }
        }
    }
}
