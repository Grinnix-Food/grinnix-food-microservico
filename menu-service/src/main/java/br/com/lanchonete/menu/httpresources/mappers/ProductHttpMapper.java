package br.com.lanchonete.menu.httpresources.mappers;

import br.com.lanchonete.menu.domain.product.Product;
import br.com.lanchonete.menu.httpresources.dtos.CreateProductRequest;
import br.com.lanchonete.menu.httpresources.dtos.ProductResponse;
import br.com.lanchonete.menu.httpresources.dtos.UpdateProductRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductHttpMapper {

    @Mapping(target = "id", ignore = true)
    Product toDomain(CreateProductRequest request);

    @Mapping(target = "id", ignore = true)
    Product toDomain(UpdateProductRequest request);

    ProductResponse toResponse(Product product);
}
