package br.com.lanchonete.order.httpresources.controllers;

import br.com.lanchonete.order.core.business.order.CancelOrderUseCase;
import br.com.lanchonete.order.core.business.order.CreateOrderUseCase;
import br.com.lanchonete.order.core.business.order.FindOrderByIdUseCase;
import br.com.lanchonete.order.core.business.order.FindOrdersUseCase;
import br.com.lanchonete.order.core.business.order.PayOrderUseCase;
import br.com.lanchonete.order.domain.order.Order;
import br.com.lanchonete.order.httpresources.dtos.order.CreateOrderRequest;
import br.com.lanchonete.order.httpresources.dtos.order.OrderResponse;
import br.com.lanchonete.order.httpresources.dtos.order.OrderSummaryResponse;
import br.com.lanchonete.order.httpresources.dtos.order.PayOrderResponse;
import br.com.lanchonete.order.httpresources.mappers.OrderHttpMapper;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;
    private final FindOrderByIdUseCase findOrderByIdUseCase;
    private final FindOrdersUseCase findOrdersUseCase;
    private final CancelOrderUseCase cancelOrderUseCase;
    private final PayOrderUseCase payOrderUseCase;
    private final OrderHttpMapper orderHttpMapper;

    @PostMapping
    public ResponseEntity<OrderResponse> create(@RequestBody @Valid CreateOrderRequest request) {
        Order order = createOrderUseCase.create(orderHttpMapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderHttpMapper.toResponse(order));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> findById(@PathVariable Long id) {
        Order order = findOrderByIdUseCase.findById(id);
        return ResponseEntity.ok(orderHttpMapper.toResponse(order));
    }

    @GetMapping
    public ResponseEntity<List<OrderSummaryResponse>> findAll() {
        List<OrderSummaryResponse> orders = findOrdersUseCase.findAll().stream()
                .map(orderHttpMapper::toSummaryResponse)
                .toList();
        return ResponseEntity.ok(orders);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        cancelOrderUseCase.cancel(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/pay")
    public ResponseEntity<PayOrderResponse> pay(@PathVariable Long id) {
        Order order = payOrderUseCase.pay(id);
        return ResponseEntity.ok(new PayOrderResponse(order.getId(), "APPROVED"));
    }
}
