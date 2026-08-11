package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.CreatePaymentMethodRequest;
import com.probestack.forgestudio.design.model.ListPaymentMethods200Response;
import com.probestack.forgestudio.design.model.PaymentMethod;
import com.probestack.forgestudio.design.model.PaymentMethodType;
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
import com.probestack.forgestudio.design.service.PaymentMethodsService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Controller
@RequestMapping("${openapi.agenticAIPaymentsAPI1.base-path:/v1}")
public class PaymentMethodsApiController implements PaymentMethodsApi {

    private static final Logger log = LoggerFactory.getLogger(PaymentMethodsApiController.class);

    private final PaymentMethodsService paymentMethodsService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public PaymentMethodsApiController(PaymentMethodsService paymentMethodsService, GeneratedRequestValidator generatedRequestValidator) {
        this.paymentMethodsService = paymentMethodsService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<PaymentMethod> createPaymentMethod(@RequestBody() CreatePaymentMethodRequest createPaymentMethodRequest) {
        log.info("Processing createPaymentMethod request");
        try {
            generatedRequestValidator.validate("createPaymentMethod", createPaymentMethodRequest);
            var response = paymentMethodsService.createPaymentMethod(createPaymentMethodRequest);
            log.info("createPaymentMethod completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process createPaymentMethod: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Void> deletePaymentMethod(@PathVariable() String paymentMethodId) {
        log.info("Processing deletePaymentMethod request");
        try {
            var response = paymentMethodsService.deletePaymentMethod(paymentMethodId);
            log.info("deletePaymentMethod completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process deletePaymentMethod: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<PaymentMethod> getPaymentMethod(@PathVariable() String paymentMethodId) {
        log.info("Processing getPaymentMethod request");
        try {
            var response = paymentMethodsService.getPaymentMethod(paymentMethodId);
            log.info("getPaymentMethod completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getPaymentMethod: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<ListPaymentMethods200Response> listPaymentMethods(@RequestParam() String customerId, @RequestParam() PaymentMethodType type) {
        log.info("Processing listPaymentMethods request");
        try {
            var response = paymentMethodsService.listPaymentMethods(customerId, type);
            log.info("listPaymentMethods completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listPaymentMethods: {}", e.getMessage(), e);
            throw e;
        }
    }
}
