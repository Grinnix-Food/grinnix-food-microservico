package br.com.lanchonete.menu.core.business.product;

import br.com.lanchonete.menu.domain.product.Product;
import java.util.List;

public interface FindProductsUseCase {

    List<Product> findAll();
}
