package br.com.lanchonete.notification.business.notification;

import br.com.lanchonete.notification.domain.exceptions.notification.InvalidNotificationEventException;
import br.com.lanchonete.notification.domain.notification.PaymentApprovedEvent;
import org.springframework.stereotype.Component;

@Component
public class NotificationValidator {

    private static final String EVENT_TYPE = "PAYMENT_APPROVED";
    private static final String APPROVED = "APPROVED";

    public void validate(PaymentApprovedEvent event) {
        if (event == null) {
            throw new InvalidNotificationEventException("Payment approved event must not be null");
        }
        if (!EVENT_TYPE.equals(event.getEventType())) {
            throw new InvalidNotificationEventException("Payment event type must be PAYMENT_APPROVED");
        }
        if (event.getOrderId() == null || event.getOrderId() <= 0) {
            throw new InvalidNotificationEventException("Order id must be greater than zero");
        }
        if (event.getPaymentId() == null || event.getPaymentId() <= 0) {
            throw new InvalidNotificationEventException("Payment id must be greater than zero");
        }
        if (!APPROVED.equals(event.getStatus())) {
            throw new InvalidNotificationEventException("Payment event status must be APPROVED");
        }
        if (event.getCorrelationId() == null || event.getCorrelationId().isBlank()) {
            throw new InvalidNotificationEventException("Correlation id must not be blank");
        }
        if (event.getCreatedAt() == null) {
            throw new InvalidNotificationEventException("Payment event created at must not be null");
        }
    }
}
