package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.probestack.forgestudio.design.model.SpendingPolicy;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * CreateAgentRequest
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")public class CreateAgentRequest {

  private String name;

  private String description;

  private SpendingPolicy spendingPolicy;

  public CreateAgentRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public CreateAgentRequest(String name) {
    this.name = name;
  }

  public CreateAgentRequest name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
  */
  @NotNull @Size(min = 1)   @Schema(name = "name", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public CreateAgentRequest description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
  */
    @Schema(name = "description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public CreateAgentRequest spendingPolicy(SpendingPolicy spendingPolicy) {
    this.spendingPolicy = spendingPolicy;
    return this;
  }

  /**
   * Get spendingPolicy
   * @return spendingPolicy
  */
  @Valid   @Schema(name = "spending_policy", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("spending_policy")
  public SpendingPolicy getSpendingPolicy() {
    return spendingPolicy;
  }

  public void setSpendingPolicy(SpendingPolicy spendingPolicy) {
    this.spendingPolicy = spendingPolicy;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateAgentRequest createAgentRequest = (CreateAgentRequest) o;
    return Objects.equals(this.name, createAgentRequest.name) &&
        Objects.equals(this.description, createAgentRequest.description) &&
        Objects.equals(this.spendingPolicy, createAgentRequest.spendingPolicy);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, description, spendingPolicy);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateAgentRequest {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    spendingPolicy: ").append(toIndentedString(spendingPolicy)).append("\n");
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

