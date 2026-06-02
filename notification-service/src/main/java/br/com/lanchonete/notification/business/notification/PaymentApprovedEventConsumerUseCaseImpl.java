package br.com.lanchonete.notification.business.notification;

import br.com.lanchonete.notification.core.business.notification.RegisterPaymentApprovedNotificationUseCase;
import br.com.lanchonete.notification.core.messaging.consumers.payment.PaymentApprovedEventConsumerPort;
import br.com.lanchonete.notification.domain.notification.PaymentApprovedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentApprovedEventConsumerUseCaseImpl implements PaymentApprovedEventConsumerPort {

    private final RegisterPaymentApprovedNotificationUseCase registerPaymentApprovedNotificationUseCase;

    @Override
    public void consume(PaymentApprovedEvent event) {
        log.info("[NOTIFICATION] correlationId={} orderId={} paymentId={} consuming payment approved event",
                event.getCorrelationId(),
                event.getOrderId(),
                event.getPaymentId());
        registerPaymentApprovedNotificationUseCase.register(event);
    }
}
