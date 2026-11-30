package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Offer(
        @JsonProperty("id") String id,
        @JsonProperty("name") String name,
        @JsonProperty("phases") List<OfferPhasesItem> phases,
        @JsonProperty("metadata") Map<String, Object> metadata,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("starts_at") String startsAt,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("ends_at") String endsAt,
        @JsonProperty("active") boolean active,
        @JsonProperty("plan_ids") List<String> planIds,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("billing_interval") String billingInterval,
        @JsonProperty("managed_by") ManagedBy managedBy,
        @JsonProperty("created_at") String createdAt,
        @JsonProperty("updated_at") String updatedAt,
        @JsonProperty("object") String object,
        @JsonProperty("livemode") boolean livemode
) {}
