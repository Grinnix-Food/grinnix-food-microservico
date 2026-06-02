package br.com.lanchonete.menu.persistence.adapters;

import br.com.lanchonete.menu.core.persistence.product.ProductPersistencePort;
import br.com.lanchonete.menu.domain.product.Product;
import br.com.lanchonete.menu.persistence.mappers.ProductPersistenceMapper;
import br.com.lanchonete.menu.persistence.repositories.ProductRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductRepositoryAdapter implements ProductPersistencePort {

    private final ProductRepository productRepository;
    private final ProductPersistenceMapper productPersistenceMapper;

    @Override
    public Product save(Product product) {
        return productPersistenceMapper.toDomain(
                productRepository.save(productPersistenceMapper.toModel(product))
        );
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id)
                .map(productPersistenceMapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll().stream()
                .map(productPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsById(Long id) {
        return productRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
}
