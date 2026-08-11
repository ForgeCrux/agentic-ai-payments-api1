package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.probestack.forgestudio.design.model.Money;
import com.probestack.forgestudio.design.model.PaymentMethodType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * SpendingPolicy
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")public class SpendingPolicy {

  private Money maxTransaction;

  private Money dailyLimit;

  private Money monthlyLimit;

  @Valid
  private List<String> allowedCurrencies;

  @Valid
  private List<@Valid PaymentMethodType> allowedPaymentMethods;

  private Money requireHumanApprovalAbove;

  @Valid
  private List<String> allowedMerchants;

  public SpendingPolicy maxTransaction(Money maxTransaction) {
    this.maxTransaction = maxTransaction;
    return this;
  }

  /**
   * Get maxTransaction
   * @return maxTransaction
  */
  @Valid   @Schema(name = "max_transaction", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("max_transaction")
  public Money getMaxTransaction() {
    return maxTransaction;
  }

  public void setMaxTransaction(Money maxTransaction) {
    this.maxTransaction = maxTransaction;
  }

  public SpendingPolicy dailyLimit(Money dailyLimit) {
    this.dailyLimit = dailyLimit;
    return this;
  }

  /**
   * Get dailyLimit
   * @return dailyLimit
  */
  @Valid   @Schema(name = "daily_limit", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("daily_limit")
  public Money getDailyLimit() {
    return dailyLimit;
  }

  public void setDailyLimit(Money dailyLimit) {
    this.dailyLimit = dailyLimit;
  }

  public SpendingPolicy monthlyLimit(Money monthlyLimit) {
    this.monthlyLimit = monthlyLimit;
    return this;
  }

  /**
   * Get monthlyLimit
   * @return monthlyLimit
  */
  @Valid   @Schema(name = "monthly_limit", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("monthly_limit")
  public Money getMonthlyLimit() {
    return monthlyLimit;
  }

  public void setMonthlyLimit(Money monthlyLimit) {
    this.monthlyLimit = monthlyLimit;
  }

  public SpendingPolicy allowedCurrencies(List<String> allowedCurrencies) {
    this.allowedCurrencies = allowedCurrencies;
    return this;
  }

  public SpendingPolicy addAllowedCurrenciesItem(String allowedCurrenciesItem) {
    if (this.allowedCurrencies == null) {
      this.allowedCurrencies = new ArrayList<>();
    }
    this.allowedCurrencies.add(allowedCurrenciesItem);
    return this;
  }

  /**
   * Get allowedCurrencies
   * @return allowedCurrencies
  */
    @Schema(name = "allowed_currencies", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("allowed_currencies")
  public List<String> getAllowedCurrencies() {
    return allowedCurrencies;
  }

  public void setAllowedCurrencies(List<String> allowedCurrencies) {
    this.allowedCurrencies = allowedCurrencies;
  }

  public SpendingPolicy allowedPaymentMethods(List<@Valid PaymentMethodType> allowedPaymentMethods) {
    this.allowedPaymentMethods = allowedPaymentMethods;
    return this;
  }

  public SpendingPolicy addAllowedPaymentMethodsItem(PaymentMethodType allowedPaymentMethodsItem) {
    if (this.allowedPaymentMethods == null) {
      this.allowedPaymentMethods = new ArrayList<>();
    }
    this.allowedPaymentMethods.add(allowedPaymentMethodsItem);
    return this;
  }

  /**
   * Get allowedPaymentMethods
   * @return allowedPaymentMethods
  */
  @Valid   @Schema(name = "allowed_payment_methods", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("allowed_payment_methods")
  public List<@Valid PaymentMethodType> getAllowedPaymentMethods() {
    return allowedPaymentMethods;
  }

  public void setAllowedPaymentMethods(List<@Valid PaymentMethodType> allowedPaymentMethods) {
    this.allowedPaymentMethods = allowedPaymentMethods;
  }

  public SpendingPolicy requireHumanApprovalAbove(Money requireHumanApprovalAbove) {
    this.requireHumanApprovalAbove = requireHumanApprovalAbove;
    return this;
  }

  /**
   * Get requireHumanApprovalAbove
   * @return requireHumanApprovalAbove
  */
  @Valid   @Schema(name = "require_human_approval_above", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("require_human_approval_above")
  public Money getRequireHumanApprovalAbove() {
    return requireHumanApprovalAbove;
  }

  public void setRequireHumanApprovalAbove(Money requireHumanApprovalAbove) {
    this.requireHumanApprovalAbove = requireHumanApprovalAbove;
  }

  public SpendingPolicy allowedMerchants(List<String> allowedMerchants) {
    this.allowedMerchants = allowedMerchants;
    return this;
  }

  public SpendingPolicy addAllowedMerchantsItem(String allowedMerchantsItem) {
    if (this.allowedMerchants == null) {
      this.allowedMerchants = new ArrayList<>();
    }
    this.allowedMerchants.add(allowedMerchantsItem);
    return this;
  }

  /**
   * Get allowedMerchants
   * @return allowedMerchants
  */
    @Schema(name = "allowed_merchants", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("allowed_merchants")
  public List<String> getAllowedMerchants() {
    return allowedMerchants;
  }

  public void setAllowedMerchants(List<String> allowedMerchants) {
    this.allowedMerchants = allowedMerchants;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SpendingPolicy spendingPolicy = (SpendingPolicy) o;
    return Objects.equals(this.maxTransaction, spendingPolicy.maxTransaction) &&
        Objects.equals(this.dailyLimit, spendingPolicy.dailyLimit) &&
        Objects.equals(this.monthlyLimit, spendingPolicy.monthlyLimit) &&
        Objects.equals(this.allowedCurrencies, spendingPolicy.allowedCurrencies) &&
        Objects.equals(this.allowedPaymentMethods, spendingPolicy.allowedPaymentMethods) &&
        Objects.equals(this.requireHumanApprovalAbove, spendingPolicy.requireHumanApprovalAbove) &&
        Objects.equals(this.allowedMerchants, spendingPolicy.allowedMerchants);
  }

  @Override
  public int hashCode() {
    return Objects.hash(maxTransaction, dailyLimit, monthlyLimit, allowedCurrencies, allowedPaymentMethods, requireHumanApprovalAbove, allowedMerchants);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SpendingPolicy {\n");
    sb.append("    maxTransaction: ").append(toIndentedString(maxTransaction)).append("\n");
    sb.append("    dailyLimit: ").append(toIndentedString(dailyLimit)).append("\n");
    sb.append("    monthlyLimit: ").append(toIndentedString(monthlyLimit)).append("\n");
    sb.append("    allowedCurrencies: ").append(toIndentedString(allowedCurrencies)).append("\n");
    sb.append("    allowedPaymentMethods: ").append(toIndentedString(allowedPaymentMethods)).append("\n");
    sb.append("    requireHumanApprovalAbove: ").append(toIndentedString(requireHumanApprovalAbove)).append("\n");
    sb.append("    allowedMerchants: ").append(toIndentedString(allowedMerchants)).append("\n");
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

