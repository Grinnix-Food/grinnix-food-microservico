package br.com.lanchonete.notification.email.adapters;

import br.com.lanchonete.notification.core.email.notification.NotificationEmailPort;
import br.com.lanchonete.notification.domain.notification.Notification;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class KitchenMailHogEmailAdapter implements NotificationEmailPort {

    private static final String FROM = "notification-service@lanchonete.local";

    private final JavaMailSender javaMailSender;

    @Override
    public void send(Notification notification) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(FROM);
        message.setTo(notification.getRecipient());
        message.setSubject(notification.getSubject());
        message.setText(notification.getMessage() + "\n\nCorrelationId: " + notification.getCorrelationId());

        javaMailSender.send(message);
    }
}
