package br.com.lanchonete.payment.persistence.adapters;

import br.com.lanchonete.payment.core.persistence.payment.PaymentPersistencePort;
import br.com.lanchonete.payment.domain.payment.Payment;
import br.com.lanchonete.payment.persistence.mappers.PaymentPersistenceMapper;
import br.com.lanchonete.payment.persistence.repositories.PaymentRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentRepositoryAdapter implements PaymentPersistencePort {

    private final PaymentRepository paymentRepository;
    private final PaymentPersistenceMapper paymentPersistenceMapper;

    @Override
    public Payment save(Payment payment) {
        return paymentPersistenceMapper.toDomain(
                paymentRepository.save(paymentPersistenceMapper.toModel(payment))
        );
    }

    @Override
    public Optional<Payment> findById(Long id) {
        return paymentRepository.findById(id)
                .map(paymentPersistenceMapper::toDomain);
    }
}
