package br.com.lanchonete.order.persistence.adapters;

import br.com.lanchonete.order.core.persistence.order.OrderPersistencePort;
import br.com.lanchonete.order.domain.order.Order;
import br.com.lanchonete.order.persistence.mappers.OrderPersistenceMapper;
import br.com.lanchonete.order.persistence.repositories.OrderRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderPersistencePort {

    private final OrderRepository orderRepository;
    private final OrderPersistenceMapper orderPersistenceMapper;

    @Override
    public Order save(Order order) {
        return orderPersistenceMapper.toDomain(
                orderRepository.save(orderPersistenceMapper.toModel(order))
        );
    }

    @Override
    public Optional<Order> findById(Long id) {
        return orderRepository.findById(id)
                .map(orderPersistenceMapper::toDomain);
    }

    @Override
    public List<Order> findAll() {
        return orderRepository.findAll().stream()
                .map(orderPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        orderRepository.deleteById(id);
    }
}
