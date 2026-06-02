package br.com.lanchonete.menu.core.persistence.product;

import br.com.lanchonete.menu.domain.product.Product;
import java.util.List;
import java.util.Optional;

public interface ProductPersistencePort {

    Product save(Product product);

    Optional<Product> findById(Long id);

    List<Product> findAll();

    boolean existsById(Long id);

    void deleteById(Long id);
}
