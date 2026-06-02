package br.com.lanchonete.payment.core.persistence.payment;

import br.com.lanchonete.payment.domain.payment.Payment;
import java.util.Optional;

public interface PaymentPersistencePort {

    Payment save(Payment payment);

    Optional<Payment> findById(Long id);
}
