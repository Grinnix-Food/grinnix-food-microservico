package br.com.lanchonete.menu.core.business.product;

import br.com.lanchonete.menu.domain.product.Product;

public interface UpdateProductUseCase {

    Product update(Long id, Product product);
}
