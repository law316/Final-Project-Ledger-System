package net.ikwa.financialledger.receipt.controller;

import net.ikwa.financialledger.receipt.dto.ReceiptViewResponse;
import net.ikwa.financialledger.receipt.service.ReceiptPdfService;
import net.ikwa.financialledger.receipt.service.ReceiptService;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/receipts")
public class ReceiptController {

    private final ReceiptService receiptService;
    private final ReceiptPdfService receiptPdfService;

    public ReceiptController(ReceiptService receiptService,
                             ReceiptPdfService receiptPdfService) {
        this.receiptService = receiptService;
        this.receiptPdfService = receiptPdfService;
    }

    @GetMapping("/{paymentId}")
    public String viewReceipt(@PathVariable Long paymentId, Model model) {
        ReceiptViewResponse receipt = receiptService.getReceiptData(paymentId);
        model.addAttribute("receipt", receipt);
        return "receipt";
    }

    @GetMapping("/{paymentId}/pdf")
    public ResponseEntity<byte[]> downloadReceiptPdf(@PathVariable Long paymentId) {
        byte[] pdfBytes = receiptPdfService.generateReceiptPdf(paymentId);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(
                ContentDisposition.inline()
                        .filename("receipt-" + paymentId + ".pdf")
                        .build()
        );

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdfBytes);
    }
}