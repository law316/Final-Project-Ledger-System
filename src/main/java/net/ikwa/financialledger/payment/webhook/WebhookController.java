package net.ikwa.financialledger.payment.webhook;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/webhooks")
public class WebhookController {

    @Value("${app.webhook.secret:mock-secret}")
    private String webhookSecret;

    @PostMapping("/payment")
    public String receiveWebhook(
            @RequestHeader(name = "X-Mock-Signature", required = false) String signature,
            @RequestBody String payload
    ) {
        if (signature == null || !signature.equals(webhookSecret)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid webhook signature");
        }

        return "Webhook received successfully";
    }
}