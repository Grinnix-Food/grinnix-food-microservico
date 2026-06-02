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
public class PaymentApprovedEvent {

    private String eventType;
    private String correlationId;
    private Long paymentId;
    private Long orderId;
    private String status;
    private OffsetDateTime createdAt;
}
