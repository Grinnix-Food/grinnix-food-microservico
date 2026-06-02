package br.com.lanchonete.notification.domain.exceptions.notification;

public class InvalidNotificationEventException extends RuntimeException {

    public InvalidNotificationEventException(String message) {
        super(message);
    }
}
