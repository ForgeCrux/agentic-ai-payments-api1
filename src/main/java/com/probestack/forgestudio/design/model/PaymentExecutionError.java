package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.probestack.forgestudio.design.model.Error;
import com.probestack.forgestudio.design.model.NextAction;
import com.probestack.forgestudio.design.model.Payment;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * PaymentExecutionError
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")public class PaymentExecutionError {

  private Error error;

  private Payment payment;

  private NextAction nextAction;

  public PaymentExecutionError error(Error error) {
    this.error = error;
    return this;
  }

  /**
   * Get error
   * @return error
  */
  @Valid   @Schema(name = "error", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("error")
  public Error getError() {
    return error;
  }

  public void setError(Error error) {
    this.error = error;
  }

  public PaymentExecutionError payment(Payment payment) {
    this.payment = payment;
    return this;
  }

  /**
   * Get payment
   * @return payment
  */
  @Valid   @Schema(name = "payment", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("payment")
  public Payment getPayment() {
    return payment;
  }

  public void setPayment(Payment payment) {
    this.payment = payment;
  }

  public PaymentExecutionError nextAction(NextAction nextAction) {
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
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PaymentExecutionError paymentExecutionError = (PaymentExecutionError) o;
    return Objects.equals(this.error, paymentExecutionError.error) &&
        Objects.equals(this.payment, paymentExecutionError.payment) &&
        Objects.equals(this.nextAction, paymentExecutionError.nextAction);
  }

  @Override
  public int hashCode() {
    return Objects.hash(error, payment, nextAction);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaymentExecutionError {\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    payment: ").append(toIndentedString(payment)).append("\n");
    sb.append("    nextAction: ").append(toIndentedString(nextAction)).append("\n");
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

