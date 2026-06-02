package br.com.lanchonete.menu.business.product;

import br.com.lanchonete.menu.core.business.product.CreateProductUseCase;
import br.com.lanchonete.menu.core.persistence.product.ProductPersistencePort;
import br.com.lanchonete.menu.domain.product.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateProductUseCaseImpl implements CreateProductUseCase {

    private final ProductPersistencePort productPersistencePort;
    private final ProductValidator productValidator;

    @Override
    public Product create(Product product) {
        productValidator.validate(product);
        return productPersistencePort.save(product);
    }
}
