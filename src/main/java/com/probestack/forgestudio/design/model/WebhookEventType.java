package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonValue;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Gets or Sets WebhookEventType
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")public enum WebhookEventType {
  
  PAYMENT_INTENT_CREATED("payment_intent.created"),
  
  PAYMENT_INTENT_REQUIRES_ACTION("payment_intent.requires_action"),
  
  PAYMENT_INTENT_PROCESSING("payment_intent.processing"),
  
  PAYMENT_INTENT_SUCCEEDED("payment_intent.succeeded"),
  
  PAYMENT_INTENT_FAILED("payment_intent.failed"),
  
  PAYMENT_INTENT_CANCELED("payment_intent.canceled"),
  
  PAYMENT_AUTHORIZED("payment.authorized"),
  
  PAYMENT_CAPTURED("payment.captured"),
  
  PAYMENT_SUCCEEDED("payment.succeeded"),
  
  PAYMENT_FAILED("payment.failed"),
  
  REFUND_CREATED("refund.created"),
  
  REFUND_SUCCEEDED("refund.succeeded"),
  
  REFUND_FAILED("refund.failed"),
  
  PAYMENT_METHOD_CREATED("payment_method.created"),
  
  PAYMENT_METHOD_EXPIRED("payment_method.expired");

  private String value;

  WebhookEventType(String value) {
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
  public static WebhookEventType fromValue(String value) {
    for (WebhookEventType b : WebhookEventType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}
