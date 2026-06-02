package br.com.lanchonete.menu.persistence.mappers;

import br.com.lanchonete.menu.domain.product.Product;
import br.com.lanchonete.menu.persistence.models.ProductModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductPersistenceMapper {

    ProductModel toModel(Product product);

    Product toDomain(ProductModel productModel);
}
