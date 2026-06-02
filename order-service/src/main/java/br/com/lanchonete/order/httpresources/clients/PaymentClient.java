package br.com.lanchonete.order.httpresources.clients;

import br.com.lanchonete.order.core.http.payment.PaymentProcessingPort;
import br.com.lanchonete.order.domain.exceptions.order.PaymentProcessingException;
import br.com.lanchonete.order.httpresources.dtos.payment.PaymentRequest;
import br.com.lanchonete.order.httpresources.dtos.payment.PaymentResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import java.math.BigDecimal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Slf4j
@Component
public class PaymentClient implements PaymentProcessingPort {

    private final RestClient paymentRestClient;

    public PaymentClient(@Qualifier("paymentRestClient") RestClient paymentRestClient) {
        this.paymentRestClient = paymentRestClient;
    }

    @Override
    @Retry(name = "payment-service")
    @CircuitBreaker(name = "payment-service", fallbackMethod = "processPaymentFallback")
    public PaymentResult processPayment(Long orderId, BigDecimal amount, String correlationId) {
        PaymentResponse response = paymentRestClient.post()
                .uri("/payments")
                .header("X-Correlation-Id", correlationId)
                .body(new PaymentRequest(orderId, amount, correlationId))
                .retrieve()
                .body(PaymentResponse.class);

        if (response == null) {
            throw new PaymentProcessingException("Payment service returned an empty response");
        }

        return new PaymentResult(response.paymentId(), response.orderId(), response.status());
    }

    PaymentResult processPaymentFallback(Long orderId, BigDecimal amount, String correlationId, Throwable throwable) {
        log.error("[ORDER] correlationId={} orderId={} payment-service unavailable: {}",
                correlationId,
                orderId,
                throwable.getMessage());
        throw new PaymentProcessingException("Payment service is unavailable for order id: " + orderId);
    }
}
