package br.com.lanchonete.menu.business.product;

import br.com.lanchonete.menu.core.business.product.FindProductsUseCase;
import br.com.lanchonete.menu.core.persistence.product.ProductPersistencePort;
import br.com.lanchonete.menu.domain.product.Product;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindProductsUseCaseImpl implements FindProductsUseCase {

    private final ProductPersistencePort productPersistencePort;

    @Override
    public List<Product> findAll() {
        return productPersistencePort.findAll();
    }
}
