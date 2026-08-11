package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.CreateRefundRequest;
import com.probestack.forgestudio.design.model.ListRefunds200Response;
import com.probestack.forgestudio.design.model.Refund;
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
import com.probestack.forgestudio.design.service.RefundsService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Controller
@RequestMapping("${openapi.agenticAIPaymentsAPI1.base-path:/v1}")
public class RefundsApiController implements RefundsApi {

    private static final Logger log = LoggerFactory.getLogger(RefundsApiController.class);

    private final RefundsService refundsService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public RefundsApiController(RefundsService refundsService, GeneratedRequestValidator generatedRequestValidator) {
        this.refundsService = refundsService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<Refund> createRefund(@PathVariable() String paymentId, String idempotencyKey, @RequestBody() CreateRefundRequest createRefundRequest) {
        log.info("Processing createRefund request");
        try {
            generatedRequestValidator.validate("createRefund", createRefundRequest);
            var response = refundsService.createRefund(paymentId, idempotencyKey, createRefundRequest);
            log.info("createRefund completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process createRefund: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Refund> getRefund(@PathVariable() String refundId) {
        log.info("Processing getRefund request");
        try {
            var response = refundsService.getRefund(refundId);
            log.info("getRefund completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getRefund: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<ListRefunds200Response> listRefunds(@PathVariable() String paymentId) {
        log.info("Processing listRefunds request");
        try {
            var response = refundsService.listRefunds(paymentId);
            log.info("listRefunds completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listRefunds: {}", e.getMessage(), e);
            throw e;
        }
    }
}
