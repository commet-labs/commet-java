package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record PlanPurchaseExpiry(
        @JsonProperty("count") long count,
        @JsonProperty("interval") String interval
) {}
