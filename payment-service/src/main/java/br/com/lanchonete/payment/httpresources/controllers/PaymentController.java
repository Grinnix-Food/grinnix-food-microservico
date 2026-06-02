package br.com.lanchonete.payment.httpresources.controllers;

import br.com.lanchonete.payment.core.business.payment.FindPaymentByIdUseCase;
import br.com.lanchonete.payment.core.business.payment.ProcessPaymentUseCase;
import br.com.lanchonete.payment.domain.exceptions.payment.InvalidPaymentException;
import br.com.lanchonete.payment.domain.payment.Payment;
import br.com.lanchonete.payment.httpresources.dtos.PaymentResponse;
import br.com.lanchonete.payment.httpresources.dtos.ProcessPaymentRequest;
import br.com.lanchonete.payment.httpresources.mappers.PaymentHttpMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private static final String CORRELATION_HEADER = "X-Correlation-Id";

    private final ProcessPaymentUseCase processPaymentUseCase;
    private final FindPaymentByIdUseCase findPaymentByIdUseCase;
    private final PaymentHttpMapper paymentHttpMapper;

    @PostMapping
    public ResponseEntity<PaymentResponse> process(
            @RequestHeader(value = CORRELATION_HEADER, required = false) String correlationIdHeader,
            @RequestBody @Valid ProcessPaymentRequest request
    ) {
        validateCorrelationId(correlationIdHeader, request.correlationId());

        Payment payment = processPaymentUseCase.process(paymentHttpMapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentHttpMapper.toResponse(payment));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> findById(@PathVariable Long id) {
        Payment payment = findPaymentByIdUseCase.findById(id);
        return ResponseEntity.ok(paymentHttpMapper.toResponse(payment));
    }

    private void validateCorrelationId(String correlationIdHeader, String correlationIdBody) {
        if (StringUtils.hasText(correlationIdHeader) && !correlationIdHeader.equals(correlationIdBody)) {
            throw new InvalidPaymentException("Correlation id header does not match request body");
        }
    }
}
