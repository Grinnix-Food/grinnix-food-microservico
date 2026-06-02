package br.com.lanchonete.order.business.order;

import br.com.lanchonete.order.core.business.order.CreateOrderUseCase;
import br.com.lanchonete.order.core.http.product.ProductCatalogPort;
import br.com.lanchonete.order.core.http.product.ProductCatalogPort.ProductCatalogItem;
import br.com.lanchonete.order.core.persistence.order.OrderPersistencePort;
import br.com.lanchonete.order.domain.exceptions.order.ProductNotAvailableException;
import br.com.lanchonete.order.domain.order.Order;
import br.com.lanchonete.order.domain.order.OrderItem;
import br.com.lanchonete.order.domain.order.OrderStatus;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateOrderUseCaseImpl implements CreateOrderUseCase {

    private final OrderPersistencePort orderPersistencePort;
    private final ProductCatalogPort productCatalogPort;
    private final OrderValidator orderValidator;

    @Override
    public Order create(Order order) {
        orderValidator.validateForCreation(order);

        String correlationId = UUID.randomUUID().toString();
        log.info("[ORDER] correlationId={} creating order", correlationId);

        List<OrderItem> pricedItems = order.getItems().stream()
                .map(item -> buildPricedItem(item, correlationId))
                .toList();

        BigDecimal totalAmount = pricedItems.stream()
                .map(OrderItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order orderToCreate = Order.builder()
                .status(OrderStatus.WAITING_PAYMENT)
                .observation(order.getObservation())
                .totalAmount(totalAmount)
                .correlationId(correlationId)
                .items(pricedItems)
                .build();

        Order createdOrder = orderPersistencePort.save(orderToCreate);
        log.info("[ORDER] correlationId={} orderId={} created", correlationId, createdOrder.getId());
        return createdOrder;
    }

    private OrderItem buildPricedItem(OrderItem item, String correlationId) {
        ProductCatalogItem product = productCatalogPort.findProductById(item.getProductId(), correlationId);
        if (!product.available()) {
            throw new ProductNotAvailableException(product.id());
        }

        BigDecimal subtotal = product.price().multiply(BigDecimal.valueOf(item.getQuantity()));
        return OrderItem.builder()
                .productId(product.id())
                .quantity(item.getQuantity())
                .unitPrice(product.price())
                .subtotal(subtotal)
                .build();
    }
}
