package br.com.lanchonete.menu.persistence.repositories;

import br.com.lanchonete.menu.persistence.models.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<ProductModel, Long> {
}
