package br.com.lanchonete.order.domain.exceptions.order;

public class OrderAlreadyPaidException extends RuntimeException {

    public OrderAlreadyPaidException(Long id) {
        super("Order is already paid with id: " + id);
    }
}
