package br.com.lanchonete.menu.business.product;

import br.com.lanchonete.menu.domain.exceptions.product.InvalidProductException;
import br.com.lanchonete.menu.domain.product.Product;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
class ProductValidator {

    void validate(Product product) {
        if (product == null) {
            throw new InvalidProductException("Product cannot be null");
        }
        if (product.getName() == null || product.getName().isBlank()) {
            throw new InvalidProductException("Product name is required");
        }
        if (product.getPrice() == null || product.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidProductException("Product price must be greater than zero");
        }
    }
}
