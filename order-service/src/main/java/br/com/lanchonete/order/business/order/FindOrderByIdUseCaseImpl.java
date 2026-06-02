package br.com.lanchonete.order.business.order;

import br.com.lanchonete.order.core.business.order.FindOrderByIdUseCase;
import br.com.lanchonete.order.core.persistence.order.OrderPersistencePort;
import br.com.lanchonete.order.domain.exceptions.order.OrderNotFoundException;
import br.com.lanchonete.order.domain.order.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindOrderByIdUseCaseImpl implements FindOrderByIdUseCase {

    private final OrderPersistencePort orderPersistencePort;

    @Override
    public Order findById(Long id) {
        return orderPersistencePort.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }
}
