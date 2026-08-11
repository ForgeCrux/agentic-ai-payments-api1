package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.Authorization;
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
import com.probestack.forgestudio.design.service.AuthorizationsService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Controller
@RequestMapping("${openapi.agenticAIPaymentsAPI1.base-path:/v1}")
public class AuthorizationsApiController implements AuthorizationsApi {

    private static final Logger log = LoggerFactory.getLogger(AuthorizationsApiController.class);

    private final AuthorizationsService authorizationsService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public AuthorizationsApiController(AuthorizationsService authorizationsService, GeneratedRequestValidator generatedRequestValidator) {
        this.authorizationsService = authorizationsService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<Authorization> authorizePayment(@PathVariable() String paymentId, String idempotencyKey) {
        log.info("Processing authorizePayment request");
        try {
            var response = authorizationsService.authorizePayment(paymentId, idempotencyKey);
            log.info("authorizePayment completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process authorizePayment: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Authorization> getAuthorization(@PathVariable() String authorizationId) {
        log.info("Processing getAuthorization request");
        try {
            var response = authorizationsService.getAuthorization(authorizationId);
            log.info("getAuthorization completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getAuthorization: {}", e.getMessage(), e);
            throw e;
        }
    }
}
