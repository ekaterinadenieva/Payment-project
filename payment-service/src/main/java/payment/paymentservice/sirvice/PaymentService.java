package payment.paymentservice.sirvice;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.reactor.circuitbreaker.operator.CircuitBreakerOperator;
import io.github.resilience4j.reactor.retry.RetryOperator;
import io.github.resilience4j.retry.Retry;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import payment.paymentservice.entity.Payment;
import payment.paymentservice.model.StubPaymentDto;
import payment.paymentservice.repository.PaymentRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.UUID;

@Service
public class PaymentService {

    private final WebClient stubWebClient;
    private final PaymentRepository repository;
    private final CircuitBreaker circuitBreaker;
    private final Retry retry;

    public PaymentService(WebClient stubWebClient, PaymentRepository repository, CircuitBreaker circuitBreaker, Retry retry) {
        this.stubWebClient = stubWebClient;
        this.repository = repository;
        this.circuitBreaker = circuitBreaker;
        this.retry = retry;
    }

    public Mono<Payment> fetchAndSavePayment() {
        return stubWebClient.get()
                .uri("/stub/payment")
                .retrieve()
                .bodyToMono(StubPaymentDto.class)
                .timeout(Duration.ofMillis(500))
                .transformDeferred(CircuitBreakerOperator.of(circuitBreaker))
                .transformDeferred(RetryOperator.of(retry))
                .map(this::mapToPayment)
                .flatMap(repository::save);
    }

    public Flux<Payment> getLastPayments() {
        return repository.findTop10ByOrderByCreatedAtDesc();
    }

    private Payment mapToPayment(StubPaymentDto stub) {
        Payment payment = new Payment();
        payment.setAmount(stub.getAmount());
        payment.setCurrency(stub.getCurrency());
        payment.setClientOrderId(stub.getClientOrderId());
        payment.setCreatedAt(stub.getCreatedAt());
        return payment;
    }
}
