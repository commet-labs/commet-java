package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SubscriptionCreditsNextExpiration(
        @JsonProperty("amount") double amount,
        @JsonProperty("expires_at") String expiresAt
) {}
