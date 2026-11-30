package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UpdatePlanParamsUnusedPlanBalance(
        @JsonProperty("type") String type,
        @JsonProperty("max_plan_balance") Long maxPlanBalance
) {}
