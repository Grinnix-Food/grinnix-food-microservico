package br.com.lanchonete.payment.business.payment;

import br.com.lanchonete.payment.core.business.payment.ProcessPaymentUseCase;
import br.com.lanchonete.payment.core.messaging.producers.payment.PaymentApprovedEventProducerPort;
import br.com.lanchonete.payment.core.persistence.payment.PaymentPersistencePort;
import br.com.lanchonete.payment.domain.payment.Payment;
import br.com.lanchonete.payment.domain.payment.PaymentStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProcessPaymentUseCaseImpl implements ProcessPaymentUseCase {

    private final PaymentPersistencePort paymentPersistencePort;
    private final PaymentApprovedEventProducerPort paymentApprovedEventProducerPort;
    private final PaymentValidator paymentValidator;

    @Override
    public Payment process(Payment payment) {
        paymentValidator.validate(payment);

        log.info("[PAYMENT] correlationId={} orderId={} processing payment",
                payment.getCorrelationId(),
                payment.getOrderId());

        Payment approvedPayment = Payment.builder()
                .orderId(payment.getOrderId())
                .amount(payment.getAmount())
                .status(PaymentStatus.APPROVED)
                .correlationId(payment.getCorrelationId())
                .build();

        Payment savedPayment = paymentPersistencePort.save(approvedPayment);
        paymentApprovedEventProducerPort.publish(savedPayment);

        log.info("[PAYMENT] correlationId={} orderId={} paymentId={} approved",
                savedPayment.getCorrelationId(),
                savedPayment.getOrderId(),
                savedPayment.getId());

        return savedPayment;
    }
}
