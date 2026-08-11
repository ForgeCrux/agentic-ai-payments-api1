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
 * Gets or Sets PaymentIntentStatus
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")public enum PaymentIntentStatus {
  
  REQUIRES_PAYMENT_METHOD("requires_payment_method"),
  
  REQUIRES_CONFIRMATION("requires_confirmation"),
  
  REQUIRES_ACTION("requires_action"),
  
  PROCESSING("processing"),
  
  SUCCEEDED("succeeded"),
  
  FAILED("failed"),
  
  CANCELED("canceled"),
  
  EXPIRED("expired");

  private String value;

  PaymentIntentStatus(String value) {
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
  public static PaymentIntentStatus fromValue(String value) {
    for (PaymentIntentStatus b : PaymentIntentStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}
