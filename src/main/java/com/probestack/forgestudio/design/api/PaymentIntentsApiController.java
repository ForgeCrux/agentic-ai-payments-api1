package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.CreatePaymentIntentRequest;
import com.probestack.forgestudio.design.model.Error;
import com.probestack.forgestudio.design.model.PaymentIntent;
import com.probestack.forgestudio.design.model.PaymentIntentList;
import com.probestack.forgestudio.design.model.PaymentIntentStatus;
import com.probestack.forgestudio.design.model.UpdatePaymentIntentRequest;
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
import com.probestack.forgestudio.design.service.PaymentIntentsService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Controller
@RequestMapping("${openapi.agenticAIPaymentsAPI1.base-path:/v1}")
public class PaymentIntentsApiController implements PaymentIntentsApi {

    private static final Logger log = LoggerFactory.getLogger(PaymentIntentsApiController.class);

    private final PaymentIntentsService paymentIntentsService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public PaymentIntentsApiController(PaymentIntentsService paymentIntentsService, GeneratedRequestValidator generatedRequestValidator) {
        this.paymentIntentsService = paymentIntentsService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<PaymentIntent> cancelPaymentIntent(@PathVariable() String paymentIntentId) {
        log.info("Processing cancelPaymentIntent request");
        try {
            var response = paymentIntentsService.cancelPaymentIntent(paymentIntentId);
            log.info("cancelPaymentIntent completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process cancelPaymentIntent: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<PaymentIntent> createPaymentIntent(String idempotencyKey, @RequestBody() CreatePaymentIntentRequest createPaymentIntentRequest) {
        log.info("Processing createPaymentIntent request");
        try {
            generatedRequestValidator.validate("createPaymentIntent", createPaymentIntentRequest);
            var response = paymentIntentsService.createPaymentIntent(idempotencyKey, createPaymentIntentRequest);
            log.info("createPaymentIntent completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process createPaymentIntent: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<PaymentIntent> getPaymentIntent(@PathVariable() String paymentIntentId) {
        log.info("Processing getPaymentIntent request");
        try {
            var response = paymentIntentsService.getPaymentIntent(paymentIntentId);
            log.info("getPaymentIntent completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getPaymentIntent: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<PaymentIntentList> listPaymentIntents(@RequestParam() String customerId, @RequestParam() String agentId, @RequestParam() PaymentIntentStatus status, @RequestParam() Integer limit, @RequestParam() String cursor) {
        log.info("Processing listPaymentIntents request");
        try {
            var response = paymentIntentsService.listPaymentIntents(customerId, agentId, status, limit, cursor);
            log.info("listPaymentIntents completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listPaymentIntents: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<PaymentIntent> updatePaymentIntent(@PathVariable() String paymentIntentId, String idempotencyKey, @RequestBody() UpdatePaymentIntentRequest updatePaymentIntentRequest) {
        log.info("Processing updatePaymentIntent request");
        try {
            generatedRequestValidator.validate("updatePaymentIntent", updatePaymentIntentRequest);
            var response = paymentIntentsService.updatePaymentIntent(paymentIntentId, idempotencyKey, updatePaymentIntentRequest);
            log.info("updatePaymentIntent completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process updatePaymentIntent: {}", e.getMessage(), e);
            throw e;
        }
    }
}
