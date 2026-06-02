package br.com.lanchonete.order.core.http.product;

import java.math.BigDecimal;

public interface ProductCatalogPort {

    ProductCatalogItem findProductById(Long productId, String correlationId);

    record ProductCatalogItem(Long id, String name, BigDecimal price, boolean available) {
    }
}
