package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UpdatePlanDraftParamsCountriesItemPricesItem(
        @JsonProperty("billing_interval") String billingInterval,
        @JsonProperty("price") Long price,
        @JsonProperty("included_balance") Long includedBalance,
        @JsonProperty("follow_base") Object followBase
) {}
