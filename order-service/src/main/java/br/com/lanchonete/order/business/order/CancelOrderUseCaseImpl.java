package br.com.lanchonete.order.business.order;

import br.com.lanchonete.order.core.business.order.CancelOrderUseCase;
import br.com.lanchonete.order.core.persistence.order.OrderPersistencePort;
import br.com.lanchonete.order.domain.exceptions.order.OrderAlreadyCancelledException;
import br.com.lanchonete.order.domain.exceptions.order.OrderAlreadyPaidException;
import br.com.lanchonete.order.domain.exceptions.order.OrderNotFoundException;
import br.com.lanchonete.order.domain.order.Order;
import br.com.lanchonete.order.domain.order.OrderStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CancelOrderUseCaseImpl implements CancelOrderUseCase {

    private final OrderPersistencePort orderPersistencePort;

    @Override
    public void cancel(Long id) {
        Order order = orderPersistencePort.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        if (OrderStatus.PAID.equals(order.getStatus())) {
            throw new OrderAlreadyPaidException(id);
        }
        if (OrderStatus.CANCELLED.equals(order.getStatus())) {
            throw new OrderAlreadyCancelledException(id);
        }

        Order cancelledOrder = Order.builder()
                .id(order.getId())
                .status(OrderStatus.CANCELLED)
                .observation(order.getObservation())
                .totalAmount(order.getTotalAmount())
                .correlationId(order.getCorrelationId())
                .items(order.getItems())
                .build();

        orderPersistencePort.save(cancelledOrder);
        log.info("[ORDER] correlationId={} orderId={} cancelled", order.getCorrelationId(), id);
    }
}
