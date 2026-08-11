package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.probestack.forgestudio.design.model.PaymentIntent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.jackson.nullable.JsonNullable;
import java.util.NoSuchElementException;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * PaymentIntentList
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")public class PaymentIntentList {

  @Valid
  private List<@Valid PaymentIntent> data;

  private JsonNullable<String> nextCursor = JsonNullable.<String>undefined();

  public PaymentIntentList data(List<@Valid PaymentIntent> data) {
    this.data = data;
    return this;
  }

  public PaymentIntentList addDataItem(PaymentIntent dataItem) {
    if (this.data == null) {
      this.data = new ArrayList<>();
    }
    this.data.add(dataItem);
    return this;
  }

  /**
   * Get data
   * @return data
  */
  @Valid   @Schema(name = "data", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("data")
  public List<@Valid PaymentIntent> getData() {
    return data;
  }

  public void setData(List<@Valid PaymentIntent> data) {
    this.data = data;
  }

  public PaymentIntentList nextCursor(String nextCursor) {
    this.nextCursor = JsonNullable.of(nextCursor);
    return this;
  }

  /**
   * Get nextCursor
   * @return nextCursor
  */
    @Schema(name = "next_cursor", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("next_cursor")
  public JsonNullable<String> getNextCursor() {
    return nextCursor;
  }

  public void setNextCursor(JsonNullable<String> nextCursor) {
    this.nextCursor = nextCursor;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PaymentIntentList paymentIntentList = (PaymentIntentList) o;
    return Objects.equals(this.data, paymentIntentList.data) &&
        equalsNullable(this.nextCursor, paymentIntentList.nextCursor);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(data, hashCodeNullable(nextCursor));
  }

  private static <T> int hashCodeNullable(JsonNullable<T> a) {
    if (a == null) {
      return 1;
    }
    return a.isPresent() ? Arrays.deepHashCode(new Object[]{a.get()}) : 31;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaymentIntentList {\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    nextCursor: ").append(toIndentedString(nextCursor)).append("\n");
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

