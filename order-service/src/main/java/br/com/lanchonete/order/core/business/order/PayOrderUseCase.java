package br.com.lanchonete.order.core.business.order;

import br.com.lanchonete.order.domain.order.Order;

public interface PayOrderUseCase {

    Order pay(Long id);
}
