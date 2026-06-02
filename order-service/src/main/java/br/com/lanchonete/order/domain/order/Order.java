package br.com.lanchonete.order.domain.order;

import java.math.BigDecimal;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    private Long id;
    private OrderStatus status;
    private String observation;
    private BigDecimal totalAmount;
    private String correlationId;
    private List<OrderItem> items;
}
