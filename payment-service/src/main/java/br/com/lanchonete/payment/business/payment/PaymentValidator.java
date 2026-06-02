package br.com.lanchonete.payment.business.payment;

import br.com.lanchonete.payment.domain.exceptions.payment.InvalidPaymentException;
import br.com.lanchonete.payment.domain.payment.Payment;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class PaymentValidator {

    public void validate(Payment payment) {
        if (payment == null) {
            throw new InvalidPaymentException("Payment must not be null");
        }
        if (payment.getOrderId() == null || payment.getOrderId() <= 0) {
            throw new InvalidPaymentException("Order id must be greater than zero");
        }
        if (payment.getAmount() == null || payment.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPaymentException("Payment amount must be greater than zero");
        }
        if (payment.getCorrelationId() == null || payment.getCorrelationId().isBlank()) {
            throw new InvalidPaymentException("Correlation id must not be blank");
        }
    }
}
