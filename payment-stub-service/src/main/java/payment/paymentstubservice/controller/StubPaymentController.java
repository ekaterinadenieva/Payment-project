package payment.paymentstubservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import payment.paymentstubservice.model.StubPayment;
import payment.paymentstubservice.service.StubPaymentService;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/stub")
public class StubPaymentController {

    private final StubPaymentService service;

    public StubPaymentController(StubPaymentService service) {
        this.service = service;
    }

    @GetMapping("/payment")
    public Mono<StubPayment> getPayment() {
        return service.generatePayment();
    }
}
