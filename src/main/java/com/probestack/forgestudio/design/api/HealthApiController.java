package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.HealthCheck200Response;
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
import com.probestack.forgestudio.design.service.HealthService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Controller
@RequestMapping("${openapi.agenticAIPaymentsAPI1.base-path:/v1}")
public class HealthApiController implements HealthApi {

    private static final Logger log = LoggerFactory.getLogger(HealthApiController.class);

    private final HealthService healthService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public HealthApiController(HealthService healthService, GeneratedRequestValidator generatedRequestValidator) {
        this.healthService = healthService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<HealthCheck200Response> healthCheck() {
        log.info("Processing healthCheck request");
        try {
            var response = healthService.healthCheck();
            log.info("healthCheck completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process healthCheck: {}", e.getMessage(), e);
            throw e;
        }
    }
}
