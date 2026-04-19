package payment.paymentservice.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import payment.paymentservice.entity.Payment;
import payment.paymentservice.sirvice.PaymentService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/payments")
@Tag(name = "Payment Controller", description = "API для работы с платежами")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/fetch")
    @Operation(
            summary = "Запросить и сохранить платеж",
            description = "Запрашивает случайный платеж из сервиса-заглушки и сохраняет его в базу данных"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Платеж успешно сохранен",
                    content = @Content(schema = @Schema(implementation = Payment.class))),
            @ApiResponse(responseCode = "500", description = "Ошибка сервера")
    })
    public Mono<Payment> fetchAndSavePayment() {
        return service.fetchAndSavePayment();
    }

    @GetMapping("/latest")
    @Operation(
            summary = "Получить последние платежи",
            description = "Возвращает последние 10 платежей, отсортированных по дате создания (от новых к старым)"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список платежей успешно получен",
                    content = @Content(schema = @Schema(implementation = Payment.class))),
            @ApiResponse(responseCode = "500", description = "Ошибка сервера")
    })
    public Flux<Payment> getLastPayments() {
        return service.getLastPayments();
    }
}
