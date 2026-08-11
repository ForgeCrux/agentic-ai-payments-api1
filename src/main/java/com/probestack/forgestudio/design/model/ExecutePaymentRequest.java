package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.HashMap;
import java.util.Map;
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
 * ExecutePaymentRequest
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Document(collection = "agentic_ai_payments_api1_payments")
public class ExecutePaymentRequest {

    private String confirmationToken;

    private String threeDsResult;

    @Valid
    private Map<String, Object> metadata = new HashMap<>();

    public ExecutePaymentRequest confirmationToken(String confirmationToken) {
        this.confirmationToken = confirmationToken;
        return this;
    }

    /**
     * Optional confirmation token proving that any required customer or human approval has been completed.
     * @return confirmationToken
     */
    @Schema(name = "confirmation_token", description = "Optional confirmation token proving that any required customer or human approval has been completed. ", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("confirmation_token")
    public String getConfirmationToken() {
        return confirmationToken;
    }

    public void setConfirmationToken(String confirmationToken) {
        this.confirmationToken = confirmationToken;
    }

    public ExecutePaymentRequest threeDsResult(String threeDsResult) {
        this.threeDsResult = threeDsResult;
        return this;
    }

    /**
     * Get threeDsResult
     * @return threeDsResult
     */
    @Schema(name = "three_ds_result", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("three_ds_result")
    public String getThreeDsResult() {
        return threeDsResult;
    }

    public void setThreeDsResult(String threeDsResult) {
        this.threeDsResult = threeDsResult;
    }

    public ExecutePaymentRequest metadata(Map<String, Object> metadata) {
        this.metadata = metadata;
        return this;
    }

    public ExecutePaymentRequest putMetadataItem(String key, Object metadataItem) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ExecutePaymentRequest executePaymentRequest = (ExecutePaymentRequest) o;
        return Objects.equals(this.confirmationToken, executePaymentRequest.confirmationToken) && Objects.equals(this.threeDsResult, executePaymentRequest.threeDsResult) && Objects.equals(this.metadata, executePaymentRequest.metadata);
    }

    @Override
    public int hashCode() {
        return Objects.hash(confirmationToken, threeDsResult, metadata);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ExecutePaymentRequest {\n");
        sb.append("    confirmationToken: ").append(toIndentedString(confirmationToken)).append("\n");
        sb.append("    threeDsResult: ").append(toIndentedString(threeDsResult)).append("\n");
        sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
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
