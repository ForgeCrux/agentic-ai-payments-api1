package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.probestack.forgestudio.design.model.Merchant;
import com.probestack.forgestudio.design.model.Money;
import com.probestack.forgestudio.design.model.NextAction;
import com.probestack.forgestudio.design.model.PaymentFailure;
import com.probestack.forgestudio.design.model.PaymentIntentStatus;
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

/**
 * PaymentIntent
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")public class PaymentIntent {

  private String id;

  private Money amount;

  private Money amountReceived;

  private PaymentIntentStatus status;

  private String customerId;

  private String agentId;

  private String paymentMethodId;

  private Merchant merchant;

  /**
   * Gets or Sets captureMethod
   */
  public enum CaptureMethodEnum {
    AUTOMATIC("automatic"),
    
    MANUAL("manual");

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
  private CaptureMethodEnum captureMethod;

  private String clientSecret;

  private NextAction nextAction;

  private PaymentFailure failure;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime createdAt;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime expiresAt;

  @Valid
  private Map<String, Object> metadata = new HashMap<>();

  public PaymentIntent() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public PaymentIntent(String id, Money amount, PaymentIntentStatus status, String customerId, String agentId) {
    this.id = id;
    this.amount = amount;
    this.status = status;
    this.customerId = customerId;
    this.agentId = agentId;
  }

  public PaymentIntent id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
  */
  @NotNull   @Schema(name = "id", example = "pi_01JABC123", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public PaymentIntent amount(Money amount) {
    this.amount = amount;
    return this;
  }

  /**
   * Get amount
   * @return amount
  */
  @NotNull @Valid   @Schema(name = "amount", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("amount")
  public Money getAmount() {
    return amount;
  }

  public void setAmount(Money amount) {
    this.amount = amount;
  }

  public PaymentIntent amountReceived(Money amountReceived) {
    this.amountReceived = amountReceived;
    return this;
  }

  /**
   * Get amountReceived
   * @return amountReceived
  */
  @Valid   @Schema(name = "amount_received", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("amount_received")
  public Money getAmountReceived() {
    return amountReceived;
  }

  public void setAmountReceived(Money amountReceived) {
    this.amountReceived = amountReceived;
  }

  public PaymentIntent status(PaymentIntentStatus status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
  */
  @NotNull @Valid   @Schema(name = "status", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("status")
  public PaymentIntentStatus getStatus() {
    return status;
  }

  public void setStatus(PaymentIntentStatus status) {
    this.status = status;
  }

  public PaymentIntent customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  /**
   * Get customerId
   * @return customerId
  */
  @NotNull   @Schema(name = "customer_id", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("customer_id")
  public String getCustomerId() {
    return customerId;
  }

  public void setCustomerId(String customerId) {
    this.customerId = customerId;
  }

  public PaymentIntent agentId(String agentId) {
    this.agentId = agentId;
    return this;
  }

  /**
   * Get agentId
   * @return agentId
  */
  @NotNull   @Schema(name = "agent_id", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("agent_id")
  public String getAgentId() {
    return agentId;
  }

  public void setAgentId(String agentId) {
    this.agentId = agentId;
  }

  public PaymentIntent paymentMethodId(String paymentMethodId) {
    this.paymentMethodId = paymentMethodId;
    return this;
  }

  /**
   * Get paymentMethodId
   * @return paymentMethodId
  */
    @Schema(name = "payment_method_id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("payment_method_id")
  public String getPaymentMethodId() {
    return paymentMethodId;
  }

  public void setPaymentMethodId(String paymentMethodId) {
    this.paymentMethodId = paymentMethodId;
  }

  public PaymentIntent merchant(Merchant merchant) {
    this.merchant = merchant;
    return this;
  }

  /**
   * Get merchant
   * @return merchant
  */
  @Valid   @Schema(name = "merchant", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("merchant")
  public Merchant getMerchant() {
    return merchant;
  }

  public void setMerchant(Merchant merchant) {
    this.merchant = merchant;
  }

  public PaymentIntent captureMethod(CaptureMethodEnum captureMethod) {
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

  public PaymentIntent clientSecret(String clientSecret) {
    this.clientSecret = clientSecret;
    return this;
  }

  /**
   * Get clientSecret
   * @return clientSecret
  */
    @Schema(name = "client_secret", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("client_secret")
  public String getClientSecret() {
    return clientSecret;
  }

  public void setClientSecret(String clientSecret) {
    this.clientSecret = clientSecret;
  }

  public PaymentIntent nextAction(NextAction nextAction) {
    this.nextAction = nextAction;
    return this;
  }

  /**
   * Get nextAction
   * @return nextAction
  */
  @Valid   @Schema(name = "next_action", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("next_action")
  public NextAction getNextAction() {
    return nextAction;
  }

  public void setNextAction(NextAction nextAction) {
    this.nextAction = nextAction;
  }

  public PaymentIntent failure(PaymentFailure failure) {
    this.failure = failure;
    return this;
  }

  /**
   * Get failure
   * @return failure
  */
  @Valid   @Schema(name = "failure", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("failure")
  public PaymentFailure getFailure() {
    return failure;
  }

  public void setFailure(PaymentFailure failure) {
    this.failure = failure;
  }

  public PaymentIntent createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Get createdAt
   * @return createdAt
  */
  @Valid   @Schema(name = "created_at", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("created_at")
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public PaymentIntent expiresAt(OffsetDateTime expiresAt) {
    this.expiresAt = expiresAt;
    return this;
  }

  /**
   * Get expiresAt
   * @return expiresAt
  */
  @Valid   @Schema(name = "expires_at", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("expires_at")
  public OffsetDateTime getExpiresAt() {
    return expiresAt;
  }

  public void setExpiresAt(OffsetDateTime expiresAt) {
    this.expiresAt = expiresAt;
  }

  public PaymentIntent metadata(Map<String, Object> metadata) {
    this.metadata = metadata;
    return this;
  }

  public PaymentIntent putMetadataItem(String key, Object metadataItem) {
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
    PaymentIntent paymentIntent = (PaymentIntent) o;
    return Objects.equals(this.id, paymentIntent.id) &&
        Objects.equals(this.amount, paymentIntent.amount) &&
        Objects.equals(this.amountReceived, paymentIntent.amountReceived) &&
        Objects.equals(this.status, paymentIntent.status) &&
        Objects.equals(this.customerId, paymentIntent.customerId) &&
        Objects.equals(this.agentId, paymentIntent.agentId) &&
        Objects.equals(this.paymentMethodId, paymentIntent.paymentMethodId) &&
        Objects.equals(this.merchant, paymentIntent.merchant) &&
        Objects.equals(this.captureMethod, paymentIntent.captureMethod) &&
        Objects.equals(this.clientSecret, paymentIntent.clientSecret) &&
        Objects.equals(this.nextAction, paymentIntent.nextAction) &&
        Objects.equals(this.failure, paymentIntent.failure) &&
        Objects.equals(this.createdAt, paymentIntent.createdAt) &&
        Objects.equals(this.expiresAt, paymentIntent.expiresAt) &&
        Objects.equals(this.metadata, paymentIntent.metadata);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, amount, amountReceived, status, customerId, agentId, paymentMethodId, merchant, captureMethod, clientSecret, nextAction, failure, createdAt, expiresAt, metadata);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaymentIntent {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    amountReceived: ").append(toIndentedString(amountReceived)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    customerId: ").append(toIndentedString(customerId)).append("\n");
    sb.append("    agentId: ").append(toIndentedString(agentId)).append("\n");
    sb.append("    paymentMethodId: ").append(toIndentedString(paymentMethodId)).append("\n");
    sb.append("    merchant: ").append(toIndentedString(merchant)).append("\n");
    sb.append("    captureMethod: ").append(toIndentedString(captureMethod)).append("\n");
    sb.append("    clientSecret: ").append(toIndentedString(clientSecret)).append("\n");
    sb.append("    nextAction: ").append(toIndentedString(nextAction)).append("\n");
    sb.append("    failure: ").append(toIndentedString(failure)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    expiresAt: ").append(toIndentedString(expiresAt)).append("\n");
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
}

