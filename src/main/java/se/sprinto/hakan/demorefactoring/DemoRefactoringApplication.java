package se.sprinto.hakan.demorefactoring;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.sprinto.hakan.demorefactoring.model.Email;
import se.sprinto.hakan.demorefactoring.model.Sms;
import se.sprinto.hakan.demorefactoring.sender.EmailSender;
import se.sprinto.hakan.demorefactoring.sender.NotificationSender;
import se.sprinto.hakan.demorefactoring.sender.SmsSender;
import se.sprinto.hakan.demorefactoring.service.NotificationService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@SpringBootApplication
public class DemoRefactoringApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(DemoRefactoringApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        List<NotificationSender> senders = List.of(new EmailSender(), new SmsSender());
        NotificationService service = new NotificationService(senders);

        Sms sms = new Sms("Ett meddelande", "0793353044");
        Email email = new Email("Ett meddelande", "hakan.json@gmail.com", "Rubrik");

        service.sendNotification(sms);

    }

    public void readFile() throws IOException {
        List<String> strings = Files.readAllLines(Path.of("file.txt"));

        strings.forEach(System.out::println);
    }
}
