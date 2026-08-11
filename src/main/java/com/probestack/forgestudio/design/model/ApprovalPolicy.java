package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * ApprovalPolicy
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")public class ApprovalPolicy {

  private Boolean required;

  /**
   * Gets or Sets approverType
   */
  public enum ApproverTypeEnum {
    CUSTOMER("customer"),
    
    MERCHANT("merchant"),
    
    ADMINISTRATOR("administrator");

    private String value;

    ApproverTypeEnum(String value) {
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
    public static ApproverTypeEnum fromValue(String value) {
      for (ApproverTypeEnum b : ApproverTypeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }
  private ApproverTypeEnum approverType;

  private String approvalToken;

  public ApprovalPolicy required(Boolean required) {
    this.required = required;
    return this;
  }

  /**
   * Get required
   * @return required
  */
    @Schema(name = "required", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("required")
  public Boolean getRequired() {
    return required;
  }

  public void setRequired(Boolean required) {
    this.required = required;
  }

  public ApprovalPolicy approverType(ApproverTypeEnum approverType) {
    this.approverType = approverType;
    return this;
  }

  /**
   * Get approverType
   * @return approverType
  */
    @Schema(name = "approver_type", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("approver_type")
  public ApproverTypeEnum getApproverType() {
    return approverType;
  }

  public void setApproverType(ApproverTypeEnum approverType) {
    this.approverType = approverType;
  }

  public ApprovalPolicy approvalToken(String approvalToken) {
    this.approvalToken = approvalToken;
    return this;
  }

  /**
   * Get approvalToken
   * @return approvalToken
  */
    @Schema(name = "approval_token", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("approval_token")
  public String getApprovalToken() {
    return approvalToken;
  }

  public void setApprovalToken(String approvalToken) {
    this.approvalToken = approvalToken;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApprovalPolicy approvalPolicy = (ApprovalPolicy) o;
    return Objects.equals(this.required, approvalPolicy.required) &&
        Objects.equals(this.approverType, approvalPolicy.approverType) &&
        Objects.equals(this.approvalToken, approvalPolicy.approvalToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(required, approverType, approvalToken);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApprovalPolicy {\n");
    sb.append("    required: ").append(toIndentedString(required)).append("\n");
    sb.append("    approverType: ").append(toIndentedString(approverType)).append("\n");
    sb.append("    approvalToken: ").append(toIndentedString(approvalToken)).append("\n");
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

