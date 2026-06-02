package br.com.lanchonete.order.domain.exceptions.order;

public class PaymentProcessingException extends RuntimeException {

    public PaymentProcessingException(String message) {
        super(message);
    }
}
