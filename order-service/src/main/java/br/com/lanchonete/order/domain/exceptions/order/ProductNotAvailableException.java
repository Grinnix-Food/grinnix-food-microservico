package br.com.lanchonete.order.domain.exceptions.order;

public class ProductNotAvailableException extends RuntimeException {

    public ProductNotAvailableException(Long productId) {
        super("Product is not available for order with id: " + productId);
    }
}
