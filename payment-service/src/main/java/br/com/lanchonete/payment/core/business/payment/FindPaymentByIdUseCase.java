package br.com.lanchonete.payment.core.business.payment;

import br.com.lanchonete.payment.domain.payment.Payment;

public interface FindPaymentByIdUseCase {

    Payment findById(Long id);
}
