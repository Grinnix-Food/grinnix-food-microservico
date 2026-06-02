package br.com.lanchonete.order.core.persistence.order;

import br.com.lanchonete.order.domain.order.Order;
import java.util.List;
import java.util.Optional;

public interface OrderPersistencePort {

    Order save(Order order);

    Optional<Order> findById(Long id);

    List<Order> findAll();

    void deleteById(Long id);
}
