package payment.paymentservice.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@AllArgsConstructor
@Schema(description = "DTO для получения платежа из сервиса-заглушки")
public class StubPaymentDto {

    @Schema(description = "Уникальный идентификатор платежа", example = "123e4567-e89b-12d3-a456-426614174000")
    private UUID id;

    @Schema(description = "Сумма платежа", example = "150.50")
    private BigDecimal amount;

    @Schema(description = "Валюта платежа", example = "RUB")
    private String currency;

    @Schema(description = "ID заказа клиента", example = "ORDER-123e4567-e89b-12d3-a456-426614174000")
    private String clientOrderId;

    @Schema(description = "Дата и время создания платежа", example = "2024-01-15T10:30:00Z")
    private Instant createdAt;
}
