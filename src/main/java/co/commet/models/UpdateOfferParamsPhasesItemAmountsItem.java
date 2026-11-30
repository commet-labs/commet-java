package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UpdateOfferParamsPhasesItemAmountsItem(
        @JsonProperty("currency") String currency,
        @JsonProperty("amount") long amount
) {}
