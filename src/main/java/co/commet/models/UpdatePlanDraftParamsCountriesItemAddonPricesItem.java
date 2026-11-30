package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UpdatePlanDraftParamsCountriesItemAddonPricesItem(
        @JsonProperty("addon_id") String addonId,
        @JsonProperty("price") Long price,
        @JsonProperty("follow_base") Object followBase
) {}
