package br.com.lanchonete.order.persistence.repositories;

import br.com.lanchonete.order.persistence.models.OrderModel;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<OrderModel, Long> {

    @Override
    @EntityGraph(attributePaths = "items")
    Optional<OrderModel> findById(Long id);

    @Override
    @EntityGraph(attributePaths = "items")
    List<OrderModel> findAll();
}
