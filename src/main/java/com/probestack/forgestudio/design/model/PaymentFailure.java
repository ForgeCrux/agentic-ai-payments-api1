package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * PaymentFailure
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")public class PaymentFailure {

  private String code;

  private String message;

  private String declineCode;

  private Boolean retryable;

  public PaymentFailure code(String code) {
    this.code = code;
    return this;
  }

  /**
   * Get code
   * @return code
  */
    @Schema(name = "code", example = "card_declined", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public PaymentFailure message(String message) {
    this.message = message;
    return this;
  }

  /**
   * Get message
   * @return message
  */
    @Schema(name = "message", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public PaymentFailure declineCode(String declineCode) {
    this.declineCode = declineCode;
    return this;
  }

  /**
   * Get declineCode
   * @return declineCode
  */
    @Schema(name = "decline_code", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("decline_code")
  public String getDeclineCode() {
    return declineCode;
  }

  public void setDeclineCode(String declineCode) {
    this.declineCode = declineCode;
  }

  public PaymentFailure retryable(Boolean retryable) {
    this.retryable = retryable;
    return this;
  }

  /**
   * Get retryable
   * @return retryable
  */
    @Schema(name = "retryable", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("retryable")
  public Boolean getRetryable() {
    return retryable;
  }

  public void setRetryable(Boolean retryable) {
    this.retryable = retryable;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PaymentFailure paymentFailure = (PaymentFailure) o;
    return Objects.equals(this.code, paymentFailure.code) &&
        Objects.equals(this.message, paymentFailure.message) &&
        Objects.equals(this.declineCode, paymentFailure.declineCode) &&
        Objects.equals(this.retryable, paymentFailure.retryable);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, message, declineCode, retryable);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaymentFailure {\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    declineCode: ").append(toIndentedString(declineCode)).append("\n");
    sb.append("    retryable: ").append(toIndentedString(retryable)).append("\n");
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

