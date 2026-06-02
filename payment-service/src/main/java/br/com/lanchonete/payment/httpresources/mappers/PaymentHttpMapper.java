package br.com.lanchonete.payment.httpresources.mappers;

import br.com.lanchonete.payment.domain.payment.Payment;
import br.com.lanchonete.payment.httpresources.dtos.PaymentResponse;
import br.com.lanchonete.payment.httpresources.dtos.ProcessPaymentRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentHttpMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    Payment toDomain(ProcessPaymentRequest request);

    @Mapping(source = "id", target = "paymentId")
    @Mapping(source = "status", target = "status")
    PaymentResponse toResponse(Payment payment);
}
