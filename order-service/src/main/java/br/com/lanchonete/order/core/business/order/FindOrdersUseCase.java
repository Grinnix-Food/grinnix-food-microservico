package br.com.lanchonete.order.core.business.order;

import br.com.lanchonete.order.domain.order.Order;
import java.util.List;

public interface FindOrdersUseCase {

    List<Order> findAll();
}
