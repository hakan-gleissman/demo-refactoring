package se.sprinto.hakan.demorefactoring.sender;

import se.sprinto.hakan.demorefactoring.model.Notification;

public interface NotificationSender {
    void send(Notification notification);

    boolean supports(Notification notification);
}
