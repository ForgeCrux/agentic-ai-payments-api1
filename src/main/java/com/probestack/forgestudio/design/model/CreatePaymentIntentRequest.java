package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.probestack.forgestudio.design.model.AgentContext;
import com.probestack.forgestudio.design.model.ApprovalPolicy;
import com.probestack.forgestudio.design.model.Merchant;
import com.probestack.forgestudio.design.model.Money;
import java.net.URI;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.format.annotation.DateTimeFormat;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.*;
import jakarta.annotation.Generated;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * CreatePaymentIntentRequest
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Document(collection = "agentic_ai_payments_api1_payment_intents")
public class CreatePaymentIntentRequest {

    private Money amount;

    private String customerId;

    private String agentId;

    private String paymentMethodId;

    private String description;

    private Merchant merchant;

    /**
     * Gets or Sets captureMethod
     */
    public enum CaptureMethodEnum {

        AUTOMATIC("automatic"), MANUAL("manual");

        private String value;

        CaptureMethodEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static CaptureMethodEnum fromValue(String value) {
            for (CaptureMethodEnum b : CaptureMethodEnum.values()) {
                if (b.value.equals(value)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + value + "'");
        }
    }

    private CaptureMethodEnum captureMethod = CaptureMethodEnum.AUTOMATIC;

    /**
     * Gets or Sets confirmationMethod
     */
    public enum ConfirmationMethodEnum {

        AUTOMATIC("automatic"), EXPLICIT("explicit");

        private String value;

        ConfirmationMethodEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static ConfirmationMethodEnum fromValue(String value) {
            for (ConfirmationMethodEnum b : ConfirmationMethodEnum.values()) {
                if (b.value.equals(value)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("Unexpected value '" + value + "'");
        }
    }

    private ConfirmationMethodEnum confirmationMethod = ConfirmationMethodEnum.AUTOMATIC;

    private URI returnUrl;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private OffsetDateTime expiresAt;

    @Valid
    private Map<String, Object> metadata = new HashMap<>();

    private AgentContext agentContext;

    private ApprovalPolicy approvalPolicy;

    public CreatePaymentIntentRequest() {
        super();
    }

    /**
     * Constructor with only required parameters
     */
    public CreatePaymentIntentRequest(Money amount, String customerId, String agentId, String paymentMethodId) {
        this.amount = amount;
        this.customerId = customerId;
        this.agentId = agentId;
        this.paymentMethodId = paymentMethodId;
    }

    public CreatePaymentIntentRequest amount(Money amount) {
        this.amount = amount;
        return this;
    }

    /**
     * Get amount
     * @return amount
     */
    @NotNull
    @Valid
    @Schema(name = "amount", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("amount")
    public Money getAmount() {
        return amount;
    }

    public void setAmount(Money amount) {
        this.amount = amount;
    }

    public CreatePaymentIntentRequest customerId(String customerId) {
        this.customerId = customerId;
        return this;
    }

    /**
     * Get customerId
     * @return customerId
     */
    @NotNull
    @Schema(name = "customer_id", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("customer_id")
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public CreatePaymentIntentRequest agentId(String agentId) {
        this.agentId = agentId;
        return this;
    }

    /**
     * Get agentId
     * @return agentId
     */
    @NotNull
    @Schema(name = "agent_id", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("agent_id")
    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public CreatePaymentIntentRequest paymentMethodId(String paymentMethodId) {
        this.paymentMethodId = paymentMethodId;
        return this;
    }

    /**
     * Get paymentMethodId
     * @return paymentMethodId
     */
    @NotNull
    @Schema(name = "payment_method_id", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("payment_method_id")
    public String getPaymentMethodId() {
        return paymentMethodId;
    }

    public void setPaymentMethodId(String paymentMethodId) {
        this.paymentMethodId = paymentMethodId;
    }

    public CreatePaymentIntentRequest description(String description) {
        this.description = description;
        return this;
    }

    /**
     * Get description
     * @return description
     */
    @Schema(name = "description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("description")
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CreatePaymentIntentRequest merchant(Merchant merchant) {
        this.merchant = merchant;
        return this;
    }

    /**
     * Get merchant
     * @return merchant
     */
    @Valid
    @Schema(name = "merchant", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("merchant")
    public Merchant getMerchant() {
        return merchant;
    }

    public void setMerchant(Merchant merchant) {
        this.merchant = merchant;
    }

    public CreatePaymentIntentRequest captureMethod(CaptureMethodEnum captureMethod) {
        this.captureMethod = captureMethod;
        return this;
    }

    /**
     * Get captureMethod
     * @return captureMethod
     */
    @Schema(name = "capture_method", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("capture_method")
    public CaptureMethodEnum getCaptureMethod() {
        return captureMethod;
    }

    public void setCaptureMethod(CaptureMethodEnum captureMethod) {
        this.captureMethod = captureMethod;
    }

    public CreatePaymentIntentRequest confirmationMethod(ConfirmationMethodEnum confirmationMethod) {
        this.confirmationMethod = confirmationMethod;
        return this;
    }

    /**
     * Get confirmationMethod
     * @return confirmationMethod
     */
    @Schema(name = "confirmation_method", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("confirmation_method")
    public ConfirmationMethodEnum getConfirmationMethod() {
        return confirmationMethod;
    }

    public void setConfirmationMethod(ConfirmationMethodEnum confirmationMethod) {
        this.confirmationMethod = confirmationMethod;
    }

    public CreatePaymentIntentRequest returnUrl(URI returnUrl) {
        this.returnUrl = returnUrl;
        return this;
    }

    /**
     * Get returnUrl
     * @return returnUrl
     */
    @Valid
    @Schema(name = "return_url", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("return_url")
    public URI getReturnUrl() {
        return returnUrl;
    }

    public void setReturnUrl(URI returnUrl) {
        this.returnUrl = returnUrl;
    }

    public CreatePaymentIntentRequest expiresAt(OffsetDateTime expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    /**
     * Get expiresAt
     * @return expiresAt
     */
    @Valid
    @Schema(name = "expires_at", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("expires_at")
    public OffsetDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(OffsetDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public CreatePaymentIntentRequest metadata(Map<String, Object> metadata) {
        this.metadata = metadata;
        return this;
    }

    public CreatePaymentIntentRequest putMetadataItem(String key, Object metadataItem) {
        if (this.metadata == null) {
            this.metadata = new HashMap<>();
        }
        this.metadata.put(key, metadataItem);
        return this;
    }

    /**
     * Get metadata
     * @return metadata
     */
    @Schema(name = "metadata", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("metadata")
    public Map<String, Object> getMetadata() {
        return metadata;
    }

    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }

    public CreatePaymentIntentRequest agentContext(AgentContext agentContext) {
        this.agentContext = agentContext;
        return this;
    }

    /**
     * Get agentContext
     * @return agentContext
     */
    @Valid
    @Schema(name = "agent_context", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("agent_context")
    public AgentContext getAgentContext() {
        return agentContext;
    }

    public void setAgentContext(AgentContext agentContext) {
        this.agentContext = agentContext;
    }

    public CreatePaymentIntentRequest approvalPolicy(ApprovalPolicy approvalPolicy) {
        this.approvalPolicy = approvalPolicy;
        return this;
    }

    /**
     * Get approvalPolicy
     * @return approvalPolicy
     */
    @Valid
    @Schema(name = "approval_policy", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("approval_policy")
    public ApprovalPolicy getApprovalPolicy() {
        return approvalPolicy;
    }

    public void setApprovalPolicy(ApprovalPolicy approvalPolicy) {
        this.approvalPolicy = approvalPolicy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CreatePaymentIntentRequest createPaymentIntentRequest = (CreatePaymentIntentRequest) o;
        return Objects.equals(this.amount, createPaymentIntentRequest.amount) && Objects.equals(this.customerId, createPaymentIntentRequest.customerId) && Objects.equals(this.agentId, createPaymentIntentRequest.agentId) && Objects.equals(this.paymentMethodId, createPaymentIntentRequest.paymentMethodId) && Objects.equals(this.description, createPaymentIntentRequest.description) && Objects.equals(this.merchant, createPaymentIntentRequest.merchant) && Objects.equals(this.captureMethod, createPaymentIntentRequest.captureMethod) && Objects.equals(this.confirmationMethod, createPaymentIntentRequest.confirmationMethod) && Objects.equals(this.returnUrl, createPaymentIntentRequest.returnUrl) && Objects.equals(this.expiresAt, createPaymentIntentRequest.expiresAt) && Objects.equals(this.metadata, createPaymentIntentRequest.metadata) && Objects.equals(this.agentContext, createPaymentIntentRequest.agentContext) && Objects.equals(this.approvalPolicy, createPaymentIntentRequest.approvalPolicy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, customerId, agentId, paymentMethodId, description, merchant, captureMethod, confirmationMethod, returnUrl, expiresAt, metadata, agentContext, approvalPolicy);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreatePaymentIntentRequest {\n");
        sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
        sb.append("    customerId: ").append(toIndentedString(customerId)).append("\n");
        sb.append("    agentId: ").append(toIndentedString(agentId)).append("\n");
        sb.append("    paymentMethodId: ").append(toIndentedString(paymentMethodId)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    merchant: ").append(toIndentedString(merchant)).append("\n");
        sb.append("    captureMethod: ").append(toIndentedString(captureMethod)).append("\n");
        sb.append("    confirmationMethod: ").append(toIndentedString(confirmationMethod)).append("\n");
        sb.append("    returnUrl: ").append(toIndentedString(returnUrl)).append("\n");
        sb.append("    expiresAt: ").append(toIndentedString(expiresAt)).append("\n");
        sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
        sb.append("    agentContext: ").append(toIndentedString(agentContext)).append("\n");
        sb.append("    approvalPolicy: ").append(toIndentedString(approvalPolicy)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

    @Id()
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
