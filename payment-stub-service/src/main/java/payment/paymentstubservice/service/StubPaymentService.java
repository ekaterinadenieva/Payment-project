package payment.paymentstubservice.service;

import org.springframework.stereotype.Service;
import payment.paymentstubservice.model.StubPayment;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class StubPaymentService {


    public Mono<StubPayment> generatePayment() {

        return Mono.delay(Duration.ofMillis(200))
                .map(t -> createPayment());
    }

    private StubPayment createPayment() {
        return new StubPayment(
                UUID.randomUUID(),
                generateAmount(),
                "RUB",
                "ORDER-" + UUID.randomUUID(),
                Instant.now()
        );
    }

    private BigDecimal generateAmount() {
        return BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(10, 1000))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
