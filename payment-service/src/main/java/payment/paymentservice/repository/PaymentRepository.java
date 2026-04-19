package payment.paymentservice.repository;


import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import payment.paymentservice.entity.Payment;
import reactor.core.publisher.Flux;

import java.util.UUID;

@Repository
public interface PaymentRepository extends ReactiveCrudRepository<Payment, UUID> {
    Flux<Payment> findTop10ByOrderByCreatedAtDesc();


}
