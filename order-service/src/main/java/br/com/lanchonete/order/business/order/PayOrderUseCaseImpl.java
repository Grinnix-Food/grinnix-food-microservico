package br.com.lanchonete.order.business.order;

import br.com.lanchonete.order.core.business.order.PayOrderUseCase;
import br.com.lanchonete.order.core.http.payment.PaymentProcessingPort;
import br.com.lanchonete.order.core.http.payment.PaymentProcessingPort.PaymentResult;
import br.com.lanchonete.order.core.persistence.order.OrderPersistencePort;
import br.com.lanchonete.order.domain.exceptions.order.OrderAlreadyCancelledException;
import br.com.lanchonete.order.domain.exceptions.order.OrderAlreadyPaidException;
import br.com.lanchonete.order.domain.exceptions.order.OrderNotFoundException;
import br.com.lanchonete.order.domain.exceptions.order.PaymentProcessingException;
import br.com.lanchonete.order.domain.order.Order;
import br.com.lanchonete.order.domain.order.OrderStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PayOrderUseCaseImpl implements PayOrderUseCase {

    private static final String APPROVED = "APPROVED";

    private final OrderPersistencePort orderPersistencePort;
    private final PaymentProcessingPort paymentProcessingPort;

    @Override
    public Order pay(Long id) {
        Order order = orderPersistencePort.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        if (OrderStatus.PAID.equals(order.getStatus())) {
            throw new OrderAlreadyPaidException(id);
        }
        if (OrderStatus.CANCELLED.equals(order.getStatus())) {
            throw new OrderAlreadyCancelledException(id);
        }

        log.info("[ORDER] correlationId={} orderId={} requesting payment", order.getCorrelationId(), id);
        PaymentResult payment = paymentProcessingPort.processPayment(
                order.getId(),
                order.getTotalAmount(),
                order.getCorrelationId()
        );

        if (!APPROVED.equals(payment.status())) {
            throw new PaymentProcessingException("Payment was not approved for order id: " + id);
        }

        Order paidOrder = Order.builder()
                .id(order.getId())
                .status(OrderStatus.PAID)
                .observation(order.getObservation())
                .totalAmount(order.getTotalAmount())
                .correlationId(order.getCorrelationId())
                .items(order.getItems())
                .build();

        Order updatedOrder = orderPersistencePort.save(paidOrder);
        log.info("[ORDER] correlationId={} orderId={} paid paymentId={}",
                order.getCorrelationId(),
                id,
                payment.paymentId());
        return updatedOrder;
    }
}
