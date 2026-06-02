package br.com.lanchonete.menu.core.business.product;

import br.com.lanchonete.menu.domain.product.Product;

public interface CreateProductUseCase {

    Product create(Product product);
}
