package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.probestack.forgestudio.design.model.WebhookEventType;
import java.net.URI;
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
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * CreateWebhookRequest
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-08-11T09:37:44.977623241Z[GMT]")
@Document(collection = "agentic_ai_payments_api1_webhooks")
public class CreateWebhookRequest {

    private URI url;

    @Valid
    private List<@Valid WebhookEventType> events = new ArrayList<>();

    public CreateWebhookRequest() {
        super();
    }

    /**
     * Constructor with only required parameters
     */
    public CreateWebhookRequest(URI url, List<@Valid WebhookEventType> events) {
        this.url = url;
        this.events = events;
    }

    public CreateWebhookRequest url(URI url) {
        this.url = url;
        return this;
    }

    /**
     * Get url
     * @return url
     */
    @NotNull
    @Valid
    @Schema(name = "url", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("url")
    public URI getUrl() {
        return url;
    }

    public void setUrl(URI url) {
        this.url = url;
    }

    public CreateWebhookRequest events(List<@Valid WebhookEventType> events) {
        this.events = events;
        return this;
    }

    public CreateWebhookRequest addEventsItem(WebhookEventType eventsItem) {
        if (this.events == null) {
            this.events = new ArrayList<>();
        }
        this.events.add(eventsItem);
        return this;
    }

    /**
     * Get events
     * @return events
     */
    @NotNull
    @Valid
    @Schema(name = "events", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("events")
    public List<@Valid WebhookEventType> getEvents() {
        return events;
    }

    public void setEvents(List<@Valid WebhookEventType> events) {
        this.events = events;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CreateWebhookRequest createWebhookRequest = (CreateWebhookRequest) o;
        return Objects.equals(this.url, createWebhookRequest.url) && Objects.equals(this.events, createWebhookRequest.events);
    }

    @Override
    public int hashCode() {
        return Objects.hash(url, events);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateWebhookRequest {\n");
        sb.append("    url: ").append(toIndentedString(url)).append("\n");
        sb.append("    events: ").append(toIndentedString(events)).append("\n");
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

    @Id()
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
