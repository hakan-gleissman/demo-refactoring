package se.sprinto.hakan.demorefactoring.model;

public class Email extends Notification {
    private String subject;

    public Email(String message, String recipient, String subject) {
        super(message, recipient);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
