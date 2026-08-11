package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.Agent;
import com.probestack.forgestudio.design.model.CreateAgentRequest;
import com.probestack.forgestudio.design.model.Error;
import com.probestack.forgestudio.design.model.ListAgents200Response;
import com.probestack.forgestudio.design.model.UpdateAgentRequest;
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
import com.probestack.forgestudio.design.service.AgentsService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Controller
@RequestMapping("${openapi.agenticAIPaymentsAPI1.base-path:/v1}")
public class AgentsApiController implements AgentsApi {

    private static final Logger log = LoggerFactory.getLogger(AgentsApiController.class);

    private final AgentsService agentsService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public AgentsApiController(AgentsService agentsService, GeneratedRequestValidator generatedRequestValidator) {
        this.agentsService = agentsService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<Agent> createAgent(@RequestBody() CreateAgentRequest createAgentRequest) {
        log.info("Processing createAgent request");
        try {
            generatedRequestValidator.validate("createAgent", createAgentRequest);
            var response = agentsService.createAgent(createAgentRequest);
            log.info("createAgent completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process createAgent: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Agent> getAgent(@PathVariable() String agentId) {
        log.info("Processing getAgent request");
        try {
            var response = agentsService.getAgent(agentId);
            log.info("getAgent completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getAgent: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<ListAgents200Response> listAgents() {
        log.info("Processing listAgents request");
        try {
            var response = agentsService.listAgents();
            log.info("listAgents completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listAgents: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Agent> updateAgent(@PathVariable() String agentId, @RequestBody() UpdateAgentRequest updateAgentRequest) {
        log.info("Processing updateAgent request");
        try {
            generatedRequestValidator.validate("updateAgent", updateAgentRequest);
            var response = agentsService.updateAgent(agentId, updateAgentRequest);
            log.info("updateAgent completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process updateAgent: {}", e.getMessage(), e);
            throw e;
        }
    }
}
