package br.com.lanchonete.menu.domain.exceptions.product;

public class InvalidProductException extends RuntimeException {

    public InvalidProductException(String message) {
        super(message);
    }
}
