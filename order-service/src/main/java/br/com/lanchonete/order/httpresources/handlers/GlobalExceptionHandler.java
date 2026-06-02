package br.com.lanchonete.order.httpresources.handlers;

import br.com.lanchonete.order.domain.exceptions.order.InvalidOrderException;
import br.com.lanchonete.order.domain.exceptions.order.OrderAlreadyCancelledException;
import br.com.lanchonete.order.domain.exceptions.order.OrderAlreadyPaidException;
import br.com.lanchonete.order.domain.exceptions.order.OrderNotFoundException;
import br.com.lanchonete.order.domain.exceptions.order.PaymentProcessingException;
import br.com.lanchonete.order.domain.exceptions.order.ProductCatalogUnavailableException;
import br.com.lanchonete.order.domain.exceptions.order.ProductNotAvailableException;
import br.com.lanchonete.order.httpresources.dtos.order.ErrorResponse;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleOrderNotFound(OrderNotFoundException exception) {
        return buildResponse(HttpStatus.NOT_FOUND, exception.getMessage(), List.of());
    }

    @ExceptionHandler({
            InvalidOrderException.class,
            OrderAlreadyPaidException.class,
            OrderAlreadyCancelledException.class,
            ProductNotAvailableException.class,
            PaymentProcessingException.class
    })
    public ResponseEntity<ErrorResponse> handleBusinessException(RuntimeException exception) {
        return buildResponse(HttpStatus.BAD_REQUEST, exception.getMessage(), List.of());
    }

    @ExceptionHandler(ProductCatalogUnavailableException.class)
    public ResponseEntity<ErrorResponse> handleCatalogUnavailable(ProductCatalogUnavailableException exception) {
        return buildResponse(HttpStatus.SERVICE_UNAVAILABLE, exception.getMessage(), List.of());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException exception) {
        List<String> errors = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .toList();

        return buildResponse(HttpStatus.BAD_REQUEST, "Invalid request", errors);
    }

    private ResponseEntity<ErrorResponse> buildResponse(
            HttpStatus status,
            String message,
            List<String> errors
    ) {
        ErrorResponse response = new ErrorResponse(
                status.value(),
                message,
                errors,
                OffsetDateTime.now()
        );
        return ResponseEntity.status(status).body(response);
    }
}
