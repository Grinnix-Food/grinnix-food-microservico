package br.com.lanchonete.order.httpresources.mappers;

import br.com.lanchonete.order.domain.order.Order;
import br.com.lanchonete.order.domain.order.OrderItem;
import br.com.lanchonete.order.httpresources.dtos.order.CreateOrderItemRequest;
import br.com.lanchonete.order.httpresources.dtos.order.CreateOrderRequest;
import br.com.lanchonete.order.httpresources.dtos.order.OrderResponse;
import br.com.lanchonete.order.httpresources.dtos.order.OrderSummaryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderHttpMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "correlationId", ignore = true)
    Order toDomain(CreateOrderRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "unitPrice", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    OrderItem toDomain(CreateOrderItemRequest request);

    OrderResponse toResponse(Order order);

    OrderSummaryResponse toSummaryResponse(Order order);
}
