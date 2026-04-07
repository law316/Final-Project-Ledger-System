package net.ikwa.financialledger.payment.controller;

import jakarta.validation.Valid;
import net.ikwa.financialledger.payment.dto.CapturePaymentRequest;
import net.ikwa.financialledger.payment.dto.response.PaymentResponse;
import net.ikwa.financialledger.payment.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/capture")
    @ResponseStatus(HttpStatus.CREATED)
    public PaymentResponse capturePayment(@RequestHeader(name = "Idempotency-Key", required = false) String idempotencyKey,
                                          @Valid @RequestBody CapturePaymentRequest request) {
        return paymentService.capturePayment(idempotencyKey, request);
    }

    @GetMapping
    public List<PaymentResponse> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/{id}")
    public PaymentResponse getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }
}