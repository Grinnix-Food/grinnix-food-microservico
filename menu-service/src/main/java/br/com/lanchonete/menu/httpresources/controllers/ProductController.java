package br.com.lanchonete.menu.httpresources.controllers;

import br.com.lanchonete.menu.core.business.product.CreateProductUseCase;
import br.com.lanchonete.menu.core.business.product.DeleteProductUseCase;
import br.com.lanchonete.menu.core.business.product.FindProductByIdUseCase;
import br.com.lanchonete.menu.core.business.product.FindProductsUseCase;
import br.com.lanchonete.menu.core.business.product.UpdateProductUseCase;
import br.com.lanchonete.menu.domain.product.Product;
import br.com.lanchonete.menu.httpresources.dtos.CreateProductRequest;
import br.com.lanchonete.menu.httpresources.dtos.ProductResponse;
import br.com.lanchonete.menu.httpresources.dtos.UpdateProductRequest;
import br.com.lanchonete.menu.httpresources.mappers.ProductHttpMapper;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final CreateProductUseCase createProductUseCase;
    private final FindProductByIdUseCase findProductByIdUseCase;
    private final FindProductsUseCase findProductsUseCase;
    private final UpdateProductUseCase updateProductUseCase;
    private final DeleteProductUseCase deleteProductUseCase;
    private final ProductHttpMapper productHttpMapper;

    @PostMapping
    public ResponseEntity<ProductResponse> create(@RequestBody @Valid CreateProductRequest request) {
        Product product = createProductUseCase.create(productHttpMapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productHttpMapper.toResponse(product));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> findById(@PathVariable Long id) {
        Product product = findProductByIdUseCase.findById(id);
        return ResponseEntity.ok(productHttpMapper.toResponse(product));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> findAll() {
        List<ProductResponse> products = findProductsUseCase.findAll().stream()
                .map(productHttpMapper::toResponse)
                .toList();
        return ResponseEntity.ok(products);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid UpdateProductRequest request
    ) {
        Product product = updateProductUseCase.update(id, productHttpMapper.toDomain(request));
        return ResponseEntity.ok(productHttpMapper.toResponse(product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteProductUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
