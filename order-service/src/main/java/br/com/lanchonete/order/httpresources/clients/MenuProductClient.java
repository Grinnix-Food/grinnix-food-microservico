package br.com.lanchonete.order.httpresources.clients;

import br.com.lanchonete.order.core.http.product.ProductCatalogPort;
import br.com.lanchonete.order.domain.exceptions.order.ProductCatalogUnavailableException;
import br.com.lanchonete.order.httpresources.dtos.product.ProductResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Slf4j
@Component
public class MenuProductClient implements ProductCatalogPort {

    private final RestClient menuRestClient;

    public MenuProductClient(@Qualifier("menuRestClient") RestClient menuRestClient) {
        this.menuRestClient = menuRestClient;
    }

    @Override
    @Retry(name = "menu-service")
    @CircuitBreaker(name = "menu-service", fallbackMethod = "findProductByIdFallback")
    public ProductCatalogItem findProductById(Long productId, String correlationId) {
        ProductResponse response = menuRestClient.get()
                .uri("/products/{id}", productId)
                .header("X-Correlation-Id", correlationId)
                .retrieve()
                .body(ProductResponse.class);

        if (response == null) {
            throw new ProductCatalogUnavailableException("Menu service returned an empty product response");
        }

        return new ProductCatalogItem(
                response.id(),
                response.name(),
                response.price(),
                response.available()
        );
    }

    ProductCatalogItem findProductByIdFallback(Long productId, String correlationId, Throwable throwable) {
        log.error("[ORDER] correlationId={} productId={} menu-service unavailable: {}",
                correlationId,
                productId,
                throwable.getMessage());
        throw new ProductCatalogUnavailableException("Menu service is unavailable to validate product id: " + productId);
    }
}
