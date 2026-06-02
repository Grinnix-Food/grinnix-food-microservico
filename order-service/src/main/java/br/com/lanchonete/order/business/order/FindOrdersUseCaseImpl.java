package br.com.lanchonete.order.business.order;

import br.com.lanchonete.order.core.business.order.FindOrdersUseCase;
import br.com.lanchonete.order.core.persistence.order.OrderPersistencePort;
import br.com.lanchonete.order.domain.order.Order;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindOrdersUseCaseImpl implements FindOrdersUseCase {

    private final OrderPersistencePort orderPersistencePort;

    @Override
    public List<Order> findAll() {
        return orderPersistencePort.findAll();
    }
}
