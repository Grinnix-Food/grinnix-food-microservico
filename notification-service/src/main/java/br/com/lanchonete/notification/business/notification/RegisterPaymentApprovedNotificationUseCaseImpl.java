package br.com.lanchonete.notification.business.notification;

import br.com.lanchonete.notification.core.business.notification.RegisterPaymentApprovedNotificationUseCase;
import br.com.lanchonete.notification.core.email.notification.NotificationEmailPort;
import br.com.lanchonete.notification.core.persistence.notification.NotificationPersistencePort;
import br.com.lanchonete.notification.domain.notification.Notification;
import br.com.lanchonete.notification.domain.notification.NotificationStatus;
import br.com.lanchonete.notification.domain.notification.PaymentApprovedEvent;
import java.time.OffsetDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RegisterPaymentApprovedNotificationUseCaseImpl implements RegisterPaymentApprovedNotificationUseCase {

    private final NotificationPersistencePort notificationPersistencePort;
    private final NotificationEmailPort notificationEmailPort;
    private final NotificationValidator notificationValidator;

    @Value("${notification.kitchen-email}")
    private String kitchenEmail;

    @Override
    public Notification register(PaymentApprovedEvent event) {
        notificationValidator.validate(event);

        Notification notification = buildNotification(event, NotificationStatus.SENT, null);

        try {
            notificationEmailPort.send(notification);
            Notification savedNotification = notificationPersistencePort.save(notification);
            log.info("[NOTIFICATION] correlationId={} orderId={} paymentId={} notificationId={} sent",
                    event.getCorrelationId(),
                    event.getOrderId(),
                    event.getPaymentId(),
                    savedNotification.getId());
            return savedNotification;
        } catch (Exception exception) {
            Notification failedNotification = notificationPersistencePort.save(
                    buildNotification(event, NotificationStatus.FAILED, exception.getMessage())
            );
            log.error("[NOTIFICATION] correlationId={} orderId={} paymentId={} notificationId={} email failed: {}",
                    event.getCorrelationId(),
                    event.getOrderId(),
                    event.getPaymentId(),
                    failedNotification.getId(),
                    exception.getMessage());
            return failedNotification;
        }
    }

    private Notification buildNotification(
            PaymentApprovedEvent event,
            NotificationStatus status,
            String errorMessage
    ) {
        String subject = "Pedido enviado para cozinha";
        String message = "Pedido #" + event.getOrderId() + " foi aprovado e enviado para cozinha.";

        return Notification.builder()
                .orderId(event.getOrderId())
                .paymentId(event.getPaymentId())
                .correlationId(event.getCorrelationId())
                .recipient(kitchenEmail)
                .subject(subject)
                .message(message)
                .status(status)
                .errorMessage(errorMessage)
                .createdAt(OffsetDateTime.now())
                .build();
    }
}
