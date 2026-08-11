package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.CaptureRequest;
import com.probestack.forgestudio.design.model.Payment;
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
import com.probestack.forgestudio.design.service.CapturesService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Controller
@RequestMapping("${openapi.agenticAIPaymentsAPI1.base-path:/v1}")
public class CapturesApiController implements CapturesApi {

    private static final Logger log = LoggerFactory.getLogger(CapturesApiController.class);

    private final CapturesService capturesService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public CapturesApiController(CapturesService capturesService, GeneratedRequestValidator generatedRequestValidator) {
        this.capturesService = capturesService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<Payment> captureAuthorization(@PathVariable() String authorizationId, String idempotencyKey, @RequestBody() CaptureRequest captureRequest) {
        log.info("Processing captureAuthorization request");
        try {
            generatedRequestValidator.validate("captureAuthorization", captureRequest);
            var response = capturesService.captureAuthorization(authorizationId, idempotencyKey, captureRequest);
            log.info("captureAuthorization completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process captureAuthorization: {}", e.getMessage(), e);
            throw e;
        }
    }
}
