package payment.paymentservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient stubWebClient(WebClient.Builder builder) {
        return builder
                .baseUrl("http://payment-stub-service:8080")
                .build();
    }
}
