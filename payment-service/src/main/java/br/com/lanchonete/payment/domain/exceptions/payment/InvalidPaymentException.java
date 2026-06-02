package br.com.lanchonete.payment.domain.exceptions.payment;

public class InvalidPaymentException extends RuntimeException {

    public InvalidPaymentException(String message) {
        super(message);
    }
}
