package payment.paymentstubservice.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class StubPayment {


    private UUID id;
    private BigDecimal amount;
    private String currency;
    private String clientOrderId;
    private Instant createdAt;
}
