package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.probestack.forgestudio.design.model.Money;
import com.probestack.forgestudio.design.model.PaymentFailure;
import com.probestack.forgestudio.design.model.PaymentStatus;
import java.time.OffsetDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * Payment
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")public class Payment {

  private String id;

  private String paymentIntentId;

  private Money amount;

  private Money amountAuthorized;

  private Money amountCaptured;

  private Money amountRefunded;

  private PaymentStatus status;

  private String paymentMethodId;

  private String agentId;

  private String customerId;

  private String processor;

  private String processorTransactionId;

  private PaymentFailure failure;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime createdAt;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime updatedAt;

  public Payment() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public Payment(String id, String paymentIntentId, Money amount, PaymentStatus status) {
    this.id = id;
    this.paymentIntentId = paymentIntentId;
    this.amount = amount;
    this.status = status;
  }

  public Payment id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
  */
  @NotNull   @Schema(name = "id", example = "pay_01JABC123", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public Payment paymentIntentId(String paymentIntentId) {
    this.paymentIntentId = paymentIntentId;
    return this;
  }

  /**
   * Get paymentIntentId
   * @return paymentIntentId
  */
  @NotNull   @Schema(name = "payment_intent_id", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("payment_intent_id")
  public String getPaymentIntentId() {
    return paymentIntentId;
  }

  public void setPaymentIntentId(String paymentIntentId) {
    this.paymentIntentId = paymentIntentId;
  }

  public Payment amount(Money amount) {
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

  public Payment amountAuthorized(Money amountAuthorized) {
    this.amountAuthorized = amountAuthorized;
    return this;
  }

  /**
   * Get amountAuthorized
   * @return amountAuthorized
  */
  @Valid   @Schema(name = "amount_authorized", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("amount_authorized")
  public Money getAmountAuthorized() {
    return amountAuthorized;
  }

  public void setAmountAuthorized(Money amountAuthorized) {
    this.amountAuthorized = amountAuthorized;
  }

  public Payment amountCaptured(Money amountCaptured) {
    this.amountCaptured = amountCaptured;
    return this;
  }

  /**
   * Get amountCaptured
   * @return amountCaptured
  */
  @Valid   @Schema(name = "amount_captured", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("amount_captured")
  public Money getAmountCaptured() {
    return amountCaptured;
  }

  public void setAmountCaptured(Money amountCaptured) {
    this.amountCaptured = amountCaptured;
  }

  public Payment amountRefunded(Money amountRefunded) {
    this.amountRefunded = amountRefunded;
    return this;
  }

  /**
   * Get amountRefunded
   * @return amountRefunded
  */
  @Valid   @Schema(name = "amount_refunded", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("amount_refunded")
  public Money getAmountRefunded() {
    return amountRefunded;
  }

  public void setAmountRefunded(Money amountRefunded) {
    this.amountRefunded = amountRefunded;
  }

  public Payment status(PaymentStatus status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
  */
  @NotNull @Valid   @Schema(name = "status", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("status")
  public PaymentStatus getStatus() {
    return status;
  }

  public void setStatus(PaymentStatus status) {
    this.status = status;
  }

  public Payment paymentMethodId(String paymentMethodId) {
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

  public Payment agentId(String agentId) {
    this.agentId = agentId;
    return this;
  }

  /**
   * Get agentId
   * @return agentId
  */
    @Schema(name = "agent_id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("agent_id")
  public String getAgentId() {
    return agentId;
  }

  public void setAgentId(String agentId) {
    this.agentId = agentId;
  }

  public Payment customerId(String customerId) {
    this.customerId = customerId;
    return this;
  }

  /**
   * Get customerId
   * @return customerId
  */
    @Schema(name = "customer_id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customer_id")
  public String getCustomerId() {
    return customerId;
  }

  public void setCustomerId(String customerId) {
    this.customerId = customerId;
  }

  public Payment processor(String processor) {
    this.processor = processor;
    return this;
  }

  /**
   * Get processor
   * @return processor
  */
    @Schema(name = "processor", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("processor")
  public String getProcessor() {
    return processor;
  }

  public void setProcessor(String processor) {
    this.processor = processor;
  }

  public Payment processorTransactionId(String processorTransactionId) {
    this.processorTransactionId = processorTransactionId;
    return this;
  }

  /**
   * Get processorTransactionId
   * @return processorTransactionId
  */
    @Schema(name = "processor_transaction_id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("processor_transaction_id")
  public String getProcessorTransactionId() {
    return processorTransactionId;
  }

  public void setProcessorTransactionId(String processorTransactionId) {
    this.processorTransactionId = processorTransactionId;
  }

  public Payment failure(PaymentFailure failure) {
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

  public Payment createdAt(OffsetDateTime createdAt) {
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

  public Payment updatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * Get updatedAt
   * @return updatedAt
  */
  @Valid   @Schema(name = "updated_at", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("updated_at")
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Payment payment = (Payment) o;
    return Objects.equals(this.id, payment.id) &&
        Objects.equals(this.paymentIntentId, payment.paymentIntentId) &&
        Objects.equals(this.amount, payment.amount) &&
        Objects.equals(this.amountAuthorized, payment.amountAuthorized) &&
        Objects.equals(this.amountCaptured, payment.amountCaptured) &&
        Objects.equals(this.amountRefunded, payment.amountRefunded) &&
        Objects.equals(this.status, payment.status) &&
        Objects.equals(this.paymentMethodId, payment.paymentMethodId) &&
        Objects.equals(this.agentId, payment.agentId) &&
        Objects.equals(this.customerId, payment.customerId) &&
        Objects.equals(this.processor, payment.processor) &&
        Objects.equals(this.processorTransactionId, payment.processorTransactionId) &&
        Objects.equals(this.failure, payment.failure) &&
        Objects.equals(this.createdAt, payment.createdAt) &&
        Objects.equals(this.updatedAt, payment.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, paymentIntentId, amount, amountAuthorized, amountCaptured, amountRefunded, status, paymentMethodId, agentId, customerId, processor, processorTransactionId, failure, createdAt, updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Payment {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    paymentIntentId: ").append(toIndentedString(paymentIntentId)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    amountAuthorized: ").append(toIndentedString(amountAuthorized)).append("\n");
    sb.append("    amountCaptured: ").append(toIndentedString(amountCaptured)).append("\n");
    sb.append("    amountRefunded: ").append(toIndentedString(amountRefunded)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    paymentMethodId: ").append(toIndentedString(paymentMethodId)).append("\n");
    sb.append("    agentId: ").append(toIndentedString(agentId)).append("\n");
    sb.append("    customerId: ").append(toIndentedString(customerId)).append("\n");
    sb.append("    processor: ").append(toIndentedString(processor)).append("\n");
    sb.append("    processorTransactionId: ").append(toIndentedString(processorTransactionId)).append("\n");
    sb.append("    failure: ").append(toIndentedString(failure)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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

