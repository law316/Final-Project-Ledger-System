package net.ikwa.financialledger.receipt.service;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import net.ikwa.financialledger.receipt.dto.ReceiptViewResponse;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class ReceiptPdfService {

    private final ReceiptService receiptService;

    public ReceiptPdfService(ReceiptService receiptService) {
        this.receiptService = receiptService;
    }

    public byte[] generateReceiptPdf(Long paymentId) {
        ReceiptViewResponse receipt = receiptService.getReceiptData(paymentId);

        String html = """
                <html>
                <head>
                    <style>
                        body { font-family: Arial, sans-serif; padding: 30px; color: #222; }
                        .box { border: 1px solid #ccc; border-radius: 10px; padding: 25px; }
                        h1 { text-align: center; margin-bottom: 25px; }
                        .row { margin-bottom: 10px; }
                        .label { font-weight: bold; display: inline-block; width: 180px; }
                    </style>
                </head>
                <body>
                    <div class='box'>
                        <h1>Payment Receipt</h1>
                        <div class='row'><span class='label'>Payment ID:</span> %s</div>
                        <div class='row'><span class='label'>Payment Reference:</span> %s</div>
                        <div class='row'><span class='label'>Invoice Number:</span> %s</div>
                        <div class='row'><span class='label'>Student Name:</span> %s</div>
                        <div class='row'><span class='label'>Fee Category:</span> %s</div>
                        <div class='row'><span class='label'>Amount:</span> %s %s</div>
                        <div class='row'><span class='label'>Payment Date:</span> %s</div>
                        <div class='row'><span class='label'>Status:</span> %s</div>
                    </div>
                </body>
                </html>
                """.formatted(
                receipt.getPaymentId(),
                receipt.getPaymentReference(),
                receipt.getInvoiceNumber(),
                receipt.getStudentName(),
                receipt.getFeeCategory(),
                receipt.getCurrency(),
                receipt.getAmount(),
                receipt.getPaymentDate(),
                receipt.getStatus()
        );

        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.withHtmlContent(html, null);
            builder.toStream(outputStream);
            builder.run();
            return outputStream.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate receipt PDF", e);
        }
    }
}