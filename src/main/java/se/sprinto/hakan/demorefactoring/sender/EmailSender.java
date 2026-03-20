package se.sprinto.hakan.demorefactoring.sender;

import se.sprinto.hakan.demorefactoring.model.Email;
import se.sprinto.hakan.demorefactoring.model.Notification;

public class EmailSender implements NotificationSender {


    @Override
    public void send(Notification notification) {
        Email email = (Email) notification;
        System.out.println("Skickar email med innehåll: " + email.getMessage());
    }

    @Override
    public boolean supports(Notification notification) {
        boolean result = notification instanceof Email;
        return result;
    }
}
