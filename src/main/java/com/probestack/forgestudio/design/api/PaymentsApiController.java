package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.Error;
import com.probestack.forgestudio.design.model.ExecutePaymentRequest;
import com.probestack.forgestudio.design.model.Payment;
import com.probestack.forgestudio.design.model.PaymentExecutionError;
import com.probestack.forgestudio.design.model.PaymentList;
import com.probestack.forgestudio.design.model.PaymentStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.PaymentsService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Controller
@RequestMapping("${openapi.agenticAIPaymentsAPI1.base-path:/v1}")
public class PaymentsApiController implements PaymentsApi {

    private static final Logger log = LoggerFactory.getLogger(PaymentsApiController.class);

    private final PaymentsService paymentsService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public PaymentsApiController(PaymentsService paymentsService, GeneratedRequestValidator generatedRequestValidator) {
        this.paymentsService = paymentsService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<Payment> executePayment(@PathVariable() String paymentIntentId, String idempotencyKey, @RequestBody() ExecutePaymentRequest executePaymentRequest) {
        log.info("Processing executePayment request");
        try {
            generatedRequestValidator.validate("executePayment", executePaymentRequest);
            var response = paymentsService.executePayment(paymentIntentId, idempotencyKey, executePaymentRequest);
            log.info("executePayment completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process executePayment: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Payment> getPayment(@PathVariable() String paymentId) {
        log.info("Processing getPayment request");
        try {
            var response = paymentsService.getPayment(paymentId);
            log.info("getPayment completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getPayment: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<PaymentList> listPayments(@RequestParam() String customerId, @RequestParam() String agentId, @RequestParam() PaymentStatus status, @RequestParam() Integer limit, @RequestParam() String cursor) {
        log.info("Processing listPayments request");
        try {
            var response = paymentsService.listPayments(customerId, agentId, status, limit, cursor);
            log.info("listPayments completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listPayments: {}", e.getMessage(), e);
            throw e;
        }
    }
}
