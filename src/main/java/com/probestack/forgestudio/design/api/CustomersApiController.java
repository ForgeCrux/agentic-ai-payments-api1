package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.CreateCustomerRequest;
import com.probestack.forgestudio.design.model.Customer;
import com.probestack.forgestudio.design.model.CustomerList;
import com.probestack.forgestudio.design.model.UpdateCustomerRequest;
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
import com.probestack.forgestudio.design.service.CustomersService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Controller
@RequestMapping("${openapi.agenticAIPaymentsAPI1.base-path:/v1}")
public class CustomersApiController implements CustomersApi {

    private static final Logger log = LoggerFactory.getLogger(CustomersApiController.class);

    private final CustomersService customersService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public CustomersApiController(CustomersService customersService, GeneratedRequestValidator generatedRequestValidator) {
        this.customersService = customersService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<Customer> createCustomer(@RequestBody() CreateCustomerRequest createCustomerRequest) {
        log.info("Processing createCustomer request");
        try {
            generatedRequestValidator.validate("createCustomer", createCustomerRequest);
            var response = customersService.createCustomer(createCustomerRequest);
            log.info("createCustomer completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process createCustomer: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Customer> getCustomer(@PathVariable() String customerId) {
        log.info("Processing getCustomer request");
        try {
            var response = customersService.getCustomer(customerId);
            log.info("getCustomer completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getCustomer: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<CustomerList> listCustomers(@RequestParam() Integer limit, @RequestParam() String cursor) {
        log.info("Processing listCustomers request");
        try {
            var response = customersService.listCustomers(limit, cursor);
            log.info("listCustomers completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listCustomers: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Customer> updateCustomer(@PathVariable() String customerId, @RequestBody() UpdateCustomerRequest updateCustomerRequest) {
        log.info("Processing updateCustomer request");
        try {
            generatedRequestValidator.validate("updateCustomer", updateCustomerRequest);
            var response = customersService.updateCustomer(customerId, updateCustomerRequest);
            log.info("updateCustomer completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process updateCustomer: {}", e.getMessage(), e);
            throw e;
        }
    }
}
