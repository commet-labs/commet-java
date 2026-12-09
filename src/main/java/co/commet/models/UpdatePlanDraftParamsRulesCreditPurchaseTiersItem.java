package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UpdatePlanDraftParamsRulesCreditPurchaseTiersItem(
        @JsonProperty("from_quantity") long fromQuantity,
        @JsonProperty("unit_price") long unitPrice
) {}
