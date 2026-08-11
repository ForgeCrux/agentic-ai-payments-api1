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
 * WalletDetails
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")public class WalletDetails {

  private String provider;

  private String walletAccountId;

  public WalletDetails provider(String provider) {
    this.provider = provider;
    return this;
  }

  /**
   * Get provider
   * @return provider
  */
    @Schema(name = "provider", example = "apple_pay", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("provider")
  public String getProvider() {
    return provider;
  }

  public void setProvider(String provider) {
    this.provider = provider;
  }

  public WalletDetails walletAccountId(String walletAccountId) {
    this.walletAccountId = walletAccountId;
    return this;
  }

  /**
   * Get walletAccountId
   * @return walletAccountId
  */
    @Schema(name = "wallet_account_id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("wallet_account_id")
  public String getWalletAccountId() {
    return walletAccountId;
  }

  public void setWalletAccountId(String walletAccountId) {
    this.walletAccountId = walletAccountId;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    WalletDetails walletDetails = (WalletDetails) o;
    return Objects.equals(this.provider, walletDetails.provider) &&
        Objects.equals(this.walletAccountId, walletDetails.walletAccountId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(provider, walletAccountId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WalletDetails {\n");
    sb.append("    provider: ").append(toIndentedString(provider)).append("\n");
    sb.append("    walletAccountId: ").append(toIndentedString(walletAccountId)).append("\n");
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

