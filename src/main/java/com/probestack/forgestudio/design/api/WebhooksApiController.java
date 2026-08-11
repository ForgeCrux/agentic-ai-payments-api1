package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.CreateWebhookRequest;
import com.probestack.forgestudio.design.model.ListWebhooks200Response;
import com.probestack.forgestudio.design.model.Webhook;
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
import com.probestack.forgestudio.design.service.WebhooksService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Controller
@RequestMapping("${openapi.agenticAIPaymentsAPI1.base-path:/v1}")
public class WebhooksApiController implements WebhooksApi {

    private static final Logger log = LoggerFactory.getLogger(WebhooksApiController.class);

    private final WebhooksService webhooksService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public WebhooksApiController(WebhooksService webhooksService, GeneratedRequestValidator generatedRequestValidator) {
        this.webhooksService = webhooksService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<Webhook> createWebhook(@RequestBody() CreateWebhookRequest createWebhookRequest) {
        log.info("Processing createWebhook request");
        try {
            generatedRequestValidator.validate("createWebhook", createWebhookRequest);
            var response = webhooksService.createWebhook(createWebhookRequest);
            log.info("createWebhook completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process createWebhook: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Void> deleteWebhook(@PathVariable() String webhookId) {
        log.info("Processing deleteWebhook request");
        try {
            var response = webhooksService.deleteWebhook(webhookId);
            log.info("deleteWebhook completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process deleteWebhook: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<ListWebhooks200Response> listWebhooks() {
        log.info("Processing listWebhooks request");
        try {
            var response = webhooksService.listWebhooks();
            log.info("listWebhooks completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listWebhooks: {}", e.getMessage(), e);
            throw e;
        }
    }
}
