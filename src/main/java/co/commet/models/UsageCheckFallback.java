package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * What the SDK returns in place of UsageCheck when Commet does not answer: a 5xx, a timeout or a network error after the SDK's retries. Access is granted so an outage never blocks your product.
 */
@JsonDeserialize(using = JsonDeserializer.None.class)
@JsonIgnoreProperties(ignoreUnknown = true)
public record UsageCheckFallback(
        @JsonProperty("allowed") boolean allowed,
        @JsonProperty("fallback") boolean fallback,
        @JsonProperty("feature_code") String featureCode,
        @JsonProperty("quantity") long quantity
) implements UsageCheck {}
