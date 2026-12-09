package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UpdatePlanDraftParamsRulesTopUpTiersItem(
        @JsonProperty("from_amount") long fromAmount,
        @JsonProperty("unit_price") long unitPrice
) {}
