package se.sprinto.hakan.demorefactoring.sender;

import se.sprinto.hakan.demorefactoring.model.Notification;
import se.sprinto.hakan.demorefactoring.model.Sms;

public class SmsSender implements NotificationSender {


    @Override
    public void send(Notification notification) {
        Sms sms = (Sms) notification;
        System.out.println("Skickas sms med meddelande: " + sms.getMessage());
    }

    @Override
    public boolean supports(Notification notification) {
        boolean result = notification instanceof Sms;
        return result;
    }
}
