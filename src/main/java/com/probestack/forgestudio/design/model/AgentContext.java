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
 * Audit information describing why an AI agent initiated the transaction. 
 */
@Schema(name = "AgentContext", description = "Audit information describing why an AI agent initiated the transaction. ")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")public class AgentContext {

  private String taskId;

  private String userRequestId;

  private String purpose;

  private String reasoningReference;

  /**
   * Gets or Sets initiatedBy
   */
  public enum InitiatedByEnum {
    AGENT("agent"),
    
    USER("user"),
    
    SYSTEM("system");

    private String value;

    InitiatedByEnum(String value) {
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
    public static InitiatedByEnum fromValue(String value) {
      for (InitiatedByEnum b : InitiatedByEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }
  private InitiatedByEnum initiatedBy;

  public AgentContext taskId(String taskId) {
    this.taskId = taskId;
    return this;
  }

  /**
   * Get taskId
   * @return taskId
  */
    @Schema(name = "task_id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("task_id")
  public String getTaskId() {
    return taskId;
  }

  public void setTaskId(String taskId) {
    this.taskId = taskId;
  }

  public AgentContext userRequestId(String userRequestId) {
    this.userRequestId = userRequestId;
    return this;
  }

  /**
   * Get userRequestId
   * @return userRequestId
  */
    @Schema(name = "user_request_id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("user_request_id")
  public String getUserRequestId() {
    return userRequestId;
  }

  public void setUserRequestId(String userRequestId) {
    this.userRequestId = userRequestId;
  }

  public AgentContext purpose(String purpose) {
    this.purpose = purpose;
    return this;
  }

  /**
   * Get purpose
   * @return purpose
  */
    @Schema(name = "purpose", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("purpose")
  public String getPurpose() {
    return purpose;
  }

  public void setPurpose(String purpose) {
    this.purpose = purpose;
  }

  public AgentContext reasoningReference(String reasoningReference) {
    this.reasoningReference = reasoningReference;
    return this;
  }

  /**
   * Reference to an auditable decision record. Do not put chain-of-thought or private model reasoning in this field. 
   * @return reasoningReference
  */
    @Schema(name = "reasoning_reference", description = "Reference to an auditable decision record. Do not put chain-of-thought or private model reasoning in this field. ", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("reasoning_reference")
  public String getReasoningReference() {
    return reasoningReference;
  }

  public void setReasoningReference(String reasoningReference) {
    this.reasoningReference = reasoningReference;
  }

  public AgentContext initiatedBy(InitiatedByEnum initiatedBy) {
    this.initiatedBy = initiatedBy;
    return this;
  }

  /**
   * Get initiatedBy
   * @return initiatedBy
  */
    @Schema(name = "initiated_by", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("initiated_by")
  public InitiatedByEnum getInitiatedBy() {
    return initiatedBy;
  }

  public void setInitiatedBy(InitiatedByEnum initiatedBy) {
    this.initiatedBy = initiatedBy;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AgentContext agentContext = (AgentContext) o;
    return Objects.equals(this.taskId, agentContext.taskId) &&
        Objects.equals(this.userRequestId, agentContext.userRequestId) &&
        Objects.equals(this.purpose, agentContext.purpose) &&
        Objects.equals(this.reasoningReference, agentContext.reasoningReference) &&
        Objects.equals(this.initiatedBy, agentContext.initiatedBy);
  }

  @Override
  public int hashCode() {
    return Objects.hash(taskId, userRequestId, purpose, reasoningReference, initiatedBy);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AgentContext {\n");
    sb.append("    taskId: ").append(toIndentedString(taskId)).append("\n");
    sb.append("    userRequestId: ").append(toIndentedString(userRequestId)).append("\n");
    sb.append("    purpose: ").append(toIndentedString(purpose)).append("\n");
    sb.append("    reasoningReference: ").append(toIndentedString(reasoningReference)).append("\n");
    sb.append("    initiatedBy: ").append(toIndentedString(initiatedBy)).append("\n");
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

