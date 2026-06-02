package br.com.lanchonete.payment.persistence.mappers;

import br.com.lanchonete.payment.domain.payment.Payment;
import br.com.lanchonete.payment.persistence.models.PaymentModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentPersistenceMapper {

    PaymentModel toModel(Payment payment);

    Payment toDomain(PaymentModel paymentModel);
}
