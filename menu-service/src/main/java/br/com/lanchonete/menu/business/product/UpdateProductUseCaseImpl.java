package br.com.lanchonete.menu.business.product;

import br.com.lanchonete.menu.core.business.product.UpdateProductUseCase;
import br.com.lanchonete.menu.core.persistence.product.ProductPersistencePort;
import br.com.lanchonete.menu.domain.exceptions.product.ProductNotFoundException;
import br.com.lanchonete.menu.domain.product.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateProductUseCaseImpl implements UpdateProductUseCase {

    private final ProductPersistencePort productPersistencePort;
    private final ProductValidator productValidator;

    @Override
    public Product update(Long id, Product product) {
        productValidator.validate(product);
        if (!productPersistencePort.existsById(id)) {
            throw new ProductNotFoundException(id);
        }

        Product productToUpdate = Product.builder()
                .id(id)
                .name(product.getName())
                .price(product.getPrice())
                .available(product.isAvailable())
                .build();

        return productPersistencePort.save(productToUpdate);
    }
}
