package br.com.lanchonete.order.domain.exceptions.order;

public class ProductCatalogUnavailableException extends RuntimeException {

    public ProductCatalogUnavailableException(String message) {
        super(message);
    }
}
