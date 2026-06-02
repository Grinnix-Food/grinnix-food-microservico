package br.com.lanchonete.order.business.order;

import br.com.lanchonete.order.domain.exceptions.order.InvalidOrderException;
import br.com.lanchonete.order.domain.order.Order;
import br.com.lanchonete.order.domain.order.OrderItem;
import org.springframework.stereotype.Component;

@Component
class OrderValidator {

    void validateForCreation(Order order) {
        if (order == null) {
            throw new InvalidOrderException("Order cannot be null");
        }
        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new InvalidOrderException("Order must have at least one item");
        }
        order.getItems().forEach(this::validateItem);
    }

    private void validateItem(OrderItem item) {
        if (item.getProductId() == null) {
            throw new InvalidOrderException("Order item productId is required");
        }
        if (item.getQuantity() == null || item.getQuantity() <= 0) {
            throw new InvalidOrderException("Order item quantity must be greater than zero");
        }
    }
}
