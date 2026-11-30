package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UpdatePlanDraftParamsCountriesItemCreditPackPricesItem(
        @JsonProperty("credit_pack_id") String creditPackId,
        @JsonProperty("price") Long price,
        @JsonProperty("follow_base") Object followBase
) {}
