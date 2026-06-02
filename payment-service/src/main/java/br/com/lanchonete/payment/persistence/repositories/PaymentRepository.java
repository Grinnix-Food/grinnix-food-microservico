package br.com.lanchonete.payment.persistence.repositories;

import br.com.lanchonete.payment.persistence.models.PaymentModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<PaymentModel, Long> {
}
