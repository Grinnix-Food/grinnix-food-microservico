package br.com.lanchonete.order.httpresources.clients;

import java.time.Duration;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.convert.DurationUnit;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import static java.time.temporal.ChronoUnit.SECONDS;

@Configuration
public class RestClientConfig {

    @Bean
    @Qualifier("menuRestClient")
    RestClient menuRestClient(
            RestClient.Builder builder,
            @Value("${services.menu.base-url}") String baseUrl,
            @Value("${http-client.connect-timeout}") @DurationUnit(SECONDS) Duration connectTimeout,
            @Value("${http-client.read-timeout}") @DurationUnit(SECONDS) Duration readTimeout
    ) {
        return builder.baseUrl(baseUrl)
                .requestFactory(requestFactory(connectTimeout, readTimeout))
                .build();
    }

    @Bean
    @Qualifier("paymentRestClient")
    RestClient paymentRestClient(
            RestClient.Builder builder,
            @Value("${services.payment.base-url}") String baseUrl,
            @Value("${http-client.connect-timeout}") @DurationUnit(SECONDS) Duration connectTimeout,
            @Value("${http-client.read-timeout}") @DurationUnit(SECONDS) Duration readTimeout
    ) {
        return builder.baseUrl(baseUrl)
                .requestFactory(requestFactory(connectTimeout, readTimeout))
                .build();
    }

    private SimpleClientHttpRequestFactory requestFactory(Duration connectTimeout, Duration readTimeout) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(connectTimeout);
        factory.setReadTimeout(readTimeout);
        return factory;
    }
}
