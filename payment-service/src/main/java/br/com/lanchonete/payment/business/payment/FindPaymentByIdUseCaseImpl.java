package br.com.lanchonete.payment.business.payment;

import br.com.lanchonete.payment.core.business.payment.FindPaymentByIdUseCase;
import br.com.lanchonete.payment.core.persistence.payment.PaymentPersistencePort;
import br.com.lanchonete.payment.domain.exceptions.payment.PaymentNotFoundException;
import br.com.lanchonete.payment.domain.payment.Payment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindPaymentByIdUseCaseImpl implements FindPaymentByIdUseCase {

    private final PaymentPersistencePort paymentPersistencePort;

    @Override
    public Payment findById(Long id) {
        return paymentPersistencePort.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException(id));
    }
}
