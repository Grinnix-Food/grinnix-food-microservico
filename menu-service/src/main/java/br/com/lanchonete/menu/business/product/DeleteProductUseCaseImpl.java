package br.com.lanchonete.menu.business.product;

import br.com.lanchonete.menu.core.business.product.DeleteProductUseCase;
import br.com.lanchonete.menu.core.persistence.product.ProductPersistencePort;
import br.com.lanchonete.menu.domain.exceptions.product.ProductNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteProductUseCaseImpl implements DeleteProductUseCase {

    private final ProductPersistencePort productPersistencePort;

    @Override
    public void delete(Long id) {
        if (!productPersistencePort.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        productPersistencePort.deleteById(id);
    }
}
