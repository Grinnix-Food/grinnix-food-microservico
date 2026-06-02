package br.com.lanchonete.notification.domain.notification;

import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    private Long id;
    private Long orderId;
    private Long paymentId;
    private String correlationId;
    private String recipient;
    private String subject;
    private String message;
    private NotificationStatus status;
    private String errorMessage;
    private OffsetDateTime createdAt;
}
