package br.com.lanchonete.menu.business.product;

import br.com.lanchonete.menu.core.business.product.FindProductByIdUseCase;
import br.com.lanchonete.menu.core.persistence.product.ProductPersistencePort;
import br.com.lanchonete.menu.domain.exceptions.product.ProductNotFoundException;
import br.com.lanchonete.menu.domain.product.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindProductByIdUseCaseImpl implements FindProductByIdUseCase {

    private final ProductPersistencePort productPersistencePort;

    @Override
    public Product findById(Long id) {
        return productPersistencePort.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
}
