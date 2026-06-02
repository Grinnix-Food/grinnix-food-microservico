package br.com.lanchonete.order.persistence.mappers;

import br.com.lanchonete.order.domain.order.Order;
import br.com.lanchonete.order.domain.order.OrderItem;
import br.com.lanchonete.order.persistence.models.OrderItemModel;
import br.com.lanchonete.order.persistence.models.OrderModel;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class OrderPersistenceMapper {

    public OrderModel toModel(Order order) {
        OrderModel orderModel = OrderModel.builder()
                .id(order.getId())
                .status(order.getStatus())
                .observation(order.getObservation())
                .totalAmount(order.getTotalAmount())
                .correlationId(order.getCorrelationId())
                .items(new ArrayList<>())
                .build();

        List<OrderItemModel> items = order.getItems() == null
                ? List.of()
                : order.getItems().stream()
                .map(item -> toItemModel(item, orderModel))
                .toList();

        orderModel.getItems().addAll(items);
        return orderModel;
    }

    public Order toDomain(OrderModel orderModel) {
        List<OrderItem> items = orderModel.getItems() == null
                ? List.of()
                : orderModel.getItems().stream()
                .map(this::toItemDomain)
                .toList();

        return Order.builder()
                .id(orderModel.getId())
                .status(orderModel.getStatus())
                .observation(orderModel.getObservation())
                .totalAmount(orderModel.getTotalAmount())
                .correlationId(orderModel.getCorrelationId())
                .items(items)
                .build();
    }

    private OrderItemModel toItemModel(OrderItem item, OrderModel orderModel) {
        return OrderItemModel.builder()
                .id(item.getId())
                .productId(item.getProductId())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .subtotal(item.getSubtotal())
                .order(orderModel)
                .build();
    }

    private OrderItem toItemDomain(OrderItemModel itemModel) {
        return OrderItem.builder()
                .id(itemModel.getId())
                .productId(itemModel.getProductId())
                .quantity(itemModel.getQuantity())
                .unitPrice(itemModel.getUnitPrice())
                .subtotal(itemModel.getSubtotal())
                .build();
    }
}
